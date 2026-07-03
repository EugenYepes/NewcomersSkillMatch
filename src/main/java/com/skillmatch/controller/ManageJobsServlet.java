package com.skillmatch.controller;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.service.JobService;
import com.skillmatch.service.AnalyticsService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;
import java.util.Arrays;

@WebServlet("/manage-jobs")
public class ManageJobsServlet extends HttpServlet {

    private JobService jobService;
    private AnalyticsService analyticsService;

    @Override
    public void init() {
        this.jobService = new JobService();
        this.analyticsService = new AnalyticsService();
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

        request.getRequestDispatcher("/manage_jobs.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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

        String title = request.getParameter("title");
        String employer = request.getParameter("employer");
        String description = request.getParameter("description");
        String location = request.getParameter("location");
        String jobType = request.getParameter("jobType");
        String deadlineStr = request.getParameter("deadline");
        String[] skills = request.getParameterValues("skills");
        String[] languages = request.getParameterValues("languages");

        JobPosting job = new JobPosting();
        job.setTitle(title);
        job.setEmployer(employer);
        job.setDescription(description);
        job.setLocation(location);
        job.setJobType(jobType);
        
        if (deadlineStr != null && !deadlineStr.trim().isEmpty()) {
            job.setDeadline(Date.valueOf(deadlineStr));
        }
        
        if (skills != null) {
            job.setRequiredSkills(Arrays.asList(skills));
        }
        
        if (languages != null) {
            job.setRequiredLanguages(Arrays.asList(languages));
        }

        jobService.createJob(job);
        
        analyticsService.logCounselorActivity(user.getId(), "Created job posting: " + title);
        
        response.sendRedirect(request.getContextPath() + "/manage-jobs?success=true");
    }
}
