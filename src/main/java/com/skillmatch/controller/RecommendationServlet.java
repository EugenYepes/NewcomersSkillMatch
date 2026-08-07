package com.skillmatch.controller;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.repository.UserRepository;
import com.skillmatch.service.RecommendationService;

import javax.servlet.AsyncContext;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;

/**
 * Controller for the personalised recommendation engine.
 * </p>
 * Uses async processing (AsyncContext + shared ExecutorService) so that
 * potentially long recommendation computations do not block a Tomcat thread.
 * The request is dispatched back to recommendations.jsp only after results are
 * ready, demonstrating multi-threading within Java Servlets as required.
 */
public class RecommendationServlet extends HttpServlet {

    private final RecommendationService recommendationService;
    private final UserRepository userRepository;
    private final ExecutorService executorService;

    public RecommendationServlet(RecommendationService recommendationService,
                                  UserRepository userRepository,
                                  ExecutorService executorService) {
        this.recommendationService = recommendationService;
        this.userRepository = userRepository;
        this.executorService = executorService;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        if (user.getRole() == Role.NEWCOMER) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Access Denied: Counselors and Admins only.");
            return;
        }

        // Capture query parameters before handing off to async thread
        final String targetUserIdStr = request.getParameter("targetUserId");
        final String strategy        = request.getParameter("strategy");
        final String loc             = request.getParameter("location");
        final String type            = request.getParameter("jobType");
        final String lang            = request.getParameter("language");

        final AsyncContext asyncContext = request.startAsync();

        executorService.submit(() -> {
            try {
                // Load all newcomers for the dropdown
                List<User> newcomers = userRepository.findAllNewcomers();
                asyncContext.getRequest().setAttribute("newcomers", newcomers);

                // If a target user was selected, compute recommendations
                if (targetUserIdStr != null && !targetUserIdStr.isEmpty()) {
                    Long targetUserId = Long.parseLong(targetUserIdStr);
                    List<JobPosting> recommendations =
                            recommendationService.getRecommendations(targetUserId, strategy, loc, type, lang);
                    asyncContext.getRequest().setAttribute("recommendations", recommendations);
                }

                asyncContext.dispatch("/recommendations.jsp");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        });
    }
}
