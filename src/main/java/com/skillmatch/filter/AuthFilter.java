package com.skillmatch.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Authentication Filter — centralises the session check that was previously
 * copy-pasted across every servlet.
 * </p>
 * Mapped to {@code /*} so every request passes through here first.
 * Public paths (login, register, verify, reset password, static resources)
 * are whitelisted and allowed through without a session check.
 * All other paths require an authenticated session; unauthenticated requests
 * are redirected to the login page.
 */
@WebFilter("/*")
public class AuthFilter implements Filter {

    /** Servlet paths that do NOT require authentication. */
    private static final Set<String> PUBLIC_PATHS = new HashSet<>(Arrays.asList(
            "/login",
            "/register",
            "/verify_email",
            "/reset_password"
    ));

    @Override
    public void init(FilterConfig filterConfig) {
        // No initialisation needed
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest  request  = (HttpServletRequest)  servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String path = request.getServletPath();

        // Allow static resources (.css, .js, .jpg, .png, .ico, .jsp direct access) and public pages
        if (isPublicResource(path)) {
            chain.doFilter(request, response);
            return;
        }

        // Check for authenticated session
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            chain.doFilter(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }

    @Override
    public void destroy() {
        // No cleanup needed
    }

    private boolean isPublicResource(String path) {
        if (PUBLIC_PATHS.contains(path)) {
            return true;
        }
        // Allow static file extensions
        String lower = path.toLowerCase();
        return lower.endsWith(".css")  ||
               lower.endsWith(".js")   ||
               lower.endsWith(".png")  ||
               lower.endsWith(".jpg")  ||
               lower.endsWith(".jpeg") ||
               lower.endsWith(".ico")  ||
               lower.endsWith(".gif")  ||
               lower.endsWith(".woff") ||
               lower.endsWith(".woff2");
    }
}
