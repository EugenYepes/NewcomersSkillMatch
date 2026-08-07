package com.skillmatch.controller;

import com.skillmatch.domain.ClientProgressDTO;
import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.service.AnalyticsService;
import com.skillmatch.service.ClientService;

import javax.servlet.AsyncContext;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class AnalyticsServlet extends HttpServlet {

    private final AnalyticsService analyticsService;
    private final ClientService clientService;
    private final ExecutorService executorService;

    public AnalyticsServlet(AnalyticsService analyticsService, ClientService clientService, ExecutorService executorService) {
        this.analyticsService = analyticsService;
        this.clientService = clientService;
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
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Counselors and Admins only.");
            return;
        }

        final AsyncContext asyncContext = request.startAsync();
        // async way of retrieving the information
        executorService.submit(() -> {
            try {
                // PR0027: Track number of applications per user
                List<ClientProgressDTO> clientProgress = clientService.getClientProgress();
                asyncContext.getRequest().setAttribute("clientProgress", clientProgress);

                // PR0028: Track most viewed job categories
                Map<String, Integer> mostViewedJobs = analyticsService.getMostViewedJobTypes();
                asyncContext.getRequest().setAttribute("mostViewedJobs", mostViewedJobs);

                // PR0029: Track counselor activity
                List<String> activities = analyticsService.getCounselorActivities();
                asyncContext.getRequest().setAttribute("counselorActivities", activities);

                asyncContext.dispatch("/analytics.jsp");
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        });
    }

    @Override
    public void destroy() {
        if (executorService != null) {
            executorService.shutdown();
        }
    }
}
