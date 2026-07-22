package com.skillmatch.listener;

import com.skillmatch.repository.util.DBConnection;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppLifecycleListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Initializing Application...");
        // Initialize the connection pool and database schema on startup
        DBConnection.getInstance().initSchema();
        System.out.println("Database schema initialized and connection pool ready.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Shutting down Application...");
        // If we needed to close all connections gracefully, we'd add a method in DBConnection for it.
    }
}
