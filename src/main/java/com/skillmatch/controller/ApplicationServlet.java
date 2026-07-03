package com.skillmatch.controller;

import com.skillmatch.domain.User;
import com.skillmatch.service.ApplicationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/applications")
public class ApplicationServlet extends HttpServlet {

    private ApplicationService applicationService;

    @Override
    public void init() {
        this.applicationService = new ApplicationService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        String action = request.getParameter("action");

        if ("apply".equals(action)) {
            Long jobId = Long.parseLong(request.getParameter("jobId"));
            boolean success = applicationService.apply(user.getId(), jobId);
            if (success) {
                response.sendRedirect(request.getContextPath() + "/jobs?applied=true");
            } else {
                response.sendRedirect(request.getContextPath() + "/jobs?error=already_applied");
            }
        } else if ("reminder".equals(action)) {
            Long applicationId = Long.parseLong(request.getParameter("applicationId"));
            String reminderDate = request.getParameter("reminderDate");
            applicationService.setReminder(applicationId, reminderDate);
            response.sendRedirect(request.getContextPath() + "/dashboard?reminderSaved=true");
        } else {
            response.sendRedirect(request.getContextPath() + "/dashboard");
        }
    }
}
