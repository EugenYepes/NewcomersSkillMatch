package com.skillmatch.controller;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.service.ApplicationService;
import com.skillmatch.service.JobService;
import com.skillmatch.service.AnalyticsService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class JobsServlet extends HttpServlet {

    private final JobService jobService;
    private final ApplicationService applicationService;
    private final AnalyticsService analyticsService;

    public JobsServlet(JobService jobService, ApplicationService applicationService, AnalyticsService analyticsService) {
        this.jobService = jobService;
        this.applicationService = applicationService;
        this.analyticsService = analyticsService;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        if (user.getRole() != Role.NEWCOMER) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Only newcomers can view and apply to jobs here.");
            return;
        }

        List<JobPosting> jobs = jobService.getAllJobs();
        request.setAttribute("jobs", jobs);
        request.setAttribute("applicationService", applicationService); // To check hasApplied in JSP
        
        // Log job type views
        for (JobPosting job : jobs) {
            analyticsService.logJobTypeView(job.getJobType());
        }
        
        request.getRequestDispatcher("/jobs.jsp").forward(request, response);
    }
}
