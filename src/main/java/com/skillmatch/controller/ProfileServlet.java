package com.skillmatch.controller;

import com.skillmatch.domain.Profile;
import com.skillmatch.domain.User;
import com.skillmatch.service.ProfileService;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;

@WebServlet("/profile")
@MultipartConfig(maxFileSize = 10485760) // 10MB limit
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

        String resumeBase64 = null;
        Part filePart = request.getPart("resume");
        if (filePart != null && filePart.getSize() > 0) {
            try (InputStream fileContent = filePart.getInputStream()) {
                byte[] fileBytes = fileContent.readAllBytes();
                resumeBase64 = Base64.getEncoder().encodeToString(fileBytes);
            }
        } else {
            // Keep existing resume if no new file is uploaded
            Profile existingProfile = profileService.getProfile(user.getId());
            if (existingProfile != null) {
                resumeBase64 = existingProfile.getResumeBase64();
            }
        }

        profileService.updateProfile(user.getId(), skills, education, languages, location, resumeBase64);

        response.sendRedirect(request.getContextPath() + "/profile?success=true");
    }
}
