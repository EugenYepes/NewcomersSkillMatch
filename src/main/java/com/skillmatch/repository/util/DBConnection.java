package com.skillmatch.repository.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/products_db?createDatabaseIfNotExist=true";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = "root";

    private static DBConnection instance;
    private Connection connection;

    private DBConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
            initSchema();
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Error connecting to the database", e);
        }
    }

    public static synchronized DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
    
    private void initSchema() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS users (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "email VARCHAR(255) NOT NULL UNIQUE, " +
                "name VARCHAR(255) NOT NULL, " +
                "password VARCHAR(255) NOT NULL, " +
                "role VARCHAR(50) NOT NULL" +
                ")";
                
        String createProfilesSQL = "CREATE TABLE IF NOT EXISTS profiles (" +
                "user_id BIGINT PRIMARY KEY, " +
                "location VARCHAR(255), " +
                "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE" +
                ")";

        String createEducationSQL = "CREATE TABLE IF NOT EXISTS user_education (" +
                "user_id BIGINT, " +
                "education VARCHAR(255), " +
                "PRIMARY KEY (user_id, education), " +
                "FOREIGN KEY (user_id) REFERENCES profiles(user_id) ON DELETE CASCADE" +
                ")";

        String createSkillsSQL = "CREATE TABLE IF NOT EXISTS user_skills (" +
                "user_id BIGINT, " +
                "skill VARCHAR(255), " +
                "PRIMARY KEY (user_id, skill), " +
                "FOREIGN KEY (user_id) REFERENCES profiles(user_id) ON DELETE CASCADE" +
                ")";

        String createLanguagesSQL = "CREATE TABLE IF NOT EXISTS user_languages (" +
                "user_id BIGINT, " +
                "language VARCHAR(255), " +
                "PRIMARY KEY (user_id, language), " +
                "FOREIGN KEY (user_id) REFERENCES profiles(user_id) ON DELETE CASCADE" +
                ")";
                
        String createJobsSQL = "CREATE TABLE IF NOT EXISTS jobs (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "title VARCHAR(255), " +
                "description TEXT, " +
                "location VARCHAR(255), " +
                "job_type VARCHAR(255)" +
                ")";

        String createJobSkillsSQL = "CREATE TABLE IF NOT EXISTS job_skills (" +
                "job_id BIGINT, " +
                "skill VARCHAR(255), " +
                "PRIMARY KEY (job_id, skill), " +
                "FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE" +
                ")";

        String createJobLanguagesSQL = "CREATE TABLE IF NOT EXISTS job_languages (" +
                "job_id BIGINT, " +
                "language VARCHAR(255), " +
                "PRIMARY KEY (job_id, language), " +
                "FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE" +
                ")";

        try (Statement stmt = this.connection.createStatement()) {
            stmt.execute(createTableSQL);
            stmt.execute(createProfilesSQL);
            stmt.execute(createEducationSQL);
            stmt.execute(createSkillsSQL);
            stmt.execute(createLanguagesSQL);
            
            stmt.execute(createJobsSQL);
            stmt.execute(createJobSkillsSQL);
            stmt.execute(createJobLanguagesSQL);
            
            insertMockJobs(stmt);
        } catch (SQLException e) {
            throw new RuntimeException("Error initializing database schema", e);
        }
    }

    private void insertMockJobs(Statement stmt) throws SQLException {
        java.sql.ResultSet rs = stmt.executeQuery("SELECT count(*) FROM jobs");
        rs.next();
        if (rs.getInt(1) == 0) {
            stmt.execute("INSERT INTO jobs (title, description, location, job_type) VALUES " +
                    "('Java Developer', 'Develop backend services', 'New York', 'Full-Time'), " +
                    "('Python Engineer', 'Data engineering tasks', 'San Francisco', 'Contract'), " +
                    "('Bilingual CSR', 'Customer support in Spanish', 'Remote', 'Part-Time')");

            stmt.execute("INSERT INTO job_skills (job_id, skill) VALUES " +
                    "(1, 'Java'), (1, 'Spring'), " +
                    "(2, 'Python'), (2, 'SQL'), " +
                    "(3, 'Communication')");

            stmt.execute("INSERT INTO job_languages (job_id, language) VALUES " +
                    "(1, 'English'), " +
                    "(2, 'English'), " +
                    "(3, 'English'), (3, 'Spanish')");
        }
    }
}
