package com.skillmatch.controller;

import com.skillmatch.repository.*;
import com.skillmatch.service.*;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@WebServlet(urlPatterns = {
        "/analytics",
        "/applications",
        "/clients",
        "/dashboard",
        "/jobs",
        "/login",
        "/logout",
        "/manage_jobs",
        "/postings",
        "/profile",
        "/recommendations",
        "/register",
        "/reset_password",
        "/verify_email"
}, asyncSupported = true)
public class DispatcherServlet extends HttpServlet {

    private Map<String, HttpServlet> handlers;
    private ExecutorService executorService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        handlers = new HashMap<>();

        // 1. Instantiate shared dependencies (Repositories first)
        AnalyticsRepository analyticsRepo = new AnalyticsRepositoryImpl();
        ApplicationRepository appRepo = new ApplicationRepositoryImpl();
        JobRepository jobRepo = new JobRepositoryImpl();
        ProfileRepository profileRepo = new ProfileRepositoryImpl();
        UserRepositoryImpl userRepository = new UserRepositoryImpl();

        // Instantiate Services with injected Repositories
        AnalyticsService analyticsService = new AnalyticsService(analyticsRepo);
        ApplicationService applicationService = new ApplicationService(appRepo, jobRepo);
        AuthService authService = new AuthService(userRepository);
        ClientService clientService = new ClientService(userRepository, appRepo);
        JobService jobService = new JobService(jobRepo);
        ProfileService profileService = new ProfileService(profileRepo);
        RecommendationService recommendationService = new RecommendationService(jobRepo, profileRepo);

        this.executorService = Executors.newFixedThreadPool(10);

        try {
            // 2. Inject dependencies into Servlets via Constructors
            addHandler("/analytics", new AnalyticsServlet(analyticsService, clientService, executorService));
            addHandler("/applications", new ApplicationServlet(applicationService));
            addHandler("/clients", new ClientProgressServlet(clientService));
            addHandler("/dashboard", new DashboardServlet(applicationService));
            addHandler("/jobs", new JobsServlet(jobService, applicationService, analyticsService));
            addHandler("/login", new LoginServlet(authService));
            addHandler("/logout", new LogoutServlet());
            addHandler("/manage_jobs", new ManageJobsServlet(jobService, analyticsService));
            addHandler("/postings", new PostingsServlet(jobService));
            addHandler("/profile", new ProfileServlet(profileService));
            addHandler("/recommendations", new RecommendationServlet(recommendationService, userRepository, executorService));
            addHandler("/register", new RegisterServlet(authService));
            addHandler("/reset_password", new ResetPasswordServlet(authService));
            addHandler("/verify_email", new VerifyEmailServlet(authService));
        } catch (Exception e) {
            throw new ServletException("Failed to initialize handlers", e);
        }
    }

    private void addHandler(String path, HttpServlet handler) throws ServletException {
        handler.init(getServletConfig());
        handlers.put(path, handler);
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        HttpServlet handler = handlers.get(path);

        if (handler != null) {
            System.out.println("[FrontController] Routing request for path: " + path);
            handler.service(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "No handler found for path " + path);
        }
    }

    @Override
    public void destroy() {
        if (executorService != null) {
            executorService.shutdown();
        }
    }
}
