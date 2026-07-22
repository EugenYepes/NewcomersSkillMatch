package com.skillmatch.controller;

import com.skillmatch.service.AuthService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ResetPasswordServlet extends HttpServlet {

    private final AuthService authService;

    public ResetPasswordServlet(AuthService authService) {
        this.authService = authService;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/reset_password.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String newPassword = request.getParameter("newPassword");

        if (email != null && !email.trim().isEmpty() && newPassword != null && !newPassword.trim().isEmpty()) {
            boolean success = authService.resetPassword(email, newPassword);
            if (success) {
                request.setAttribute("successMessage", "Password has been successfully reset. You can now login.");
            } else {
                request.setAttribute("errorMessage", "Email address not found.");
            }
        } else {
            request.setAttribute("errorMessage", "Please provide both email and new password.");
        }
        request.getRequestDispatcher("/reset_password.jsp").forward(request, response);
    }
}
