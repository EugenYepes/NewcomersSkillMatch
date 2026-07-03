package com.skillmatch.controller;

import com.skillmatch.domain.User;
import com.skillmatch.service.AuthService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/verify-email")
public class VerifyEmailServlet extends HttpServlet {

    private AuthService authService;

    @Override
    public void init() {
        this.authService = new AuthService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            authService.verifyEmail(user.getId());
            user.setEmailValidated(true); // Update session user object
            session.setAttribute("user", user);
        }
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
