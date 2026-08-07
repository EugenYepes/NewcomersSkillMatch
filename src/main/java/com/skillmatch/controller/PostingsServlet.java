package com.skillmatch.controller;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.service.JobService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * Controller for the Counselor landing page.
 * </p>
 * Counselors are redirected here after login. This servlet fetches all current
 * job postings so the counselor panel view can display a summary, then forwards
 * to postings.jsp (View layer).
 */
public class PostingsServlet extends HttpServlet {

    private final JobService jobService;

    public PostingsServlet(JobService jobService) {
        this.jobService = jobService;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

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

        List<JobPosting> jobs = jobService.getAllJobs();
        request.setAttribute("jobs", jobs);

        request.getRequestDispatcher("/postings.jsp").forward(request, response);
    }
}
