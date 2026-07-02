package com.skillmatch.controller;

import com.skillmatch.domain.Profile;
import com.skillmatch.domain.User;
import com.skillmatch.service.ProfileService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private ProfileService profileService;

    @Override
    public void init() {
        this.profileService = new ProfileService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        Profile profile = profileService.getProfile(user.getId());
        
        request.setAttribute("profile", profile);
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        String[] skills = request.getParameterValues("skills");
        String[] education = request.getParameterValues("education");
        String[] languages = request.getParameterValues("languages");
        String location = request.getParameter("location");

        profileService.updateProfile(user.getId(), skills, education, languages, location);

        response.sendRedirect(request.getContextPath() + "/profile?success=true");
    }
}
