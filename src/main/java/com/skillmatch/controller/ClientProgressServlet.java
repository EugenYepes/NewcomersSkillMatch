package com.skillmatch.controller;

import com.skillmatch.domain.ClientProgressDTO;
import com.skillmatch.domain.Role;
import com.skillmatch.domain.User;
import com.skillmatch.service.ClientService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class ClientProgressServlet extends HttpServlet {

    private final ClientService clientService;

    public ClientProgressServlet(ClientService clientService) {
        this.clientService = clientService;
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

        List<ClientProgressDTO> clients = clientService.getClientProgress();
        request.setAttribute("clients", clients);
        
        request.getRequestDispatcher("/clients.jsp").forward(request, response);
    }
}
