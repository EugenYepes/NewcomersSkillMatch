package com.skillmatch.controller;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.repository.UserRepository;
import com.skillmatch.repository.UserRepositoryImpl;
import com.skillmatch.service.RecommendationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/recommendations")
public class RecommendationServlet extends HttpServlet {

    private RecommendationService recommendationService;
    private UserRepository userRepository;

    @Override
    public void init() {
        this.recommendationService = new RecommendationService();
        this.userRepository = new UserRepositoryImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        if (user.getRole() == Role.NEWCOMER) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Counselors and Admins only.");
            return;
        }
        
        // Load newcomers for dropdown
        List<User> newcomers = userRepository.findAllNewcomers();
        request.setAttribute("newcomers", newcomers);
        
        String targetUserIdStr = request.getParameter("targetUserId");
        if (targetUserIdStr != null && !targetUserIdStr.isEmpty()) {
            Long targetUserId = Long.parseLong(targetUserIdStr);
            String strategy = request.getParameter("strategy");
            String loc = request.getParameter("location");
            String type = request.getParameter("jobType");
            String lang = request.getParameter("language");
            
            List<JobPosting> recommendations = recommendationService.getRecommendations(targetUserId, strategy, loc, type, lang);
            request.setAttribute("recommendations", recommendations);
        }

        request.getRequestDispatcher("/recommendations.jsp").forward(request, response);
    }
}
