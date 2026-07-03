package com.skillmatch.controller;

import com.skillmatch.domain.ClientProgressDTO;
import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.service.AnalyticsService;
import com.skillmatch.service.ClientService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/analytics")
public class AnalyticsServlet extends HttpServlet {

    private AnalyticsService analyticsService;
    private ClientService clientService;

    @Override
    public void init() {
        this.analyticsService = new AnalyticsService();
        this.clientService = new ClientService();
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

        // PR0027: Track number of applications per user
        List<ClientProgressDTO> clientProgress = clientService.getClientProgress();
        request.setAttribute("clientProgress", clientProgress);

        // PR0028: Track most viewed job categories
        Map<String, Integer> mostViewedJobs = analyticsService.getMostViewedJobTypes();
        request.setAttribute("mostViewedJobs", mostViewedJobs);

        // PR0029: Track counselor activity
        List<String> activities = analyticsService.getCounselorActivities();
        request.setAttribute("counselorActivities", activities);

        request.getRequestDispatcher("/analytics.jsp").forward(request, response);
    }
}
