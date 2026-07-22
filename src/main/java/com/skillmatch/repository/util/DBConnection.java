package com.skillmatch.repository.util;

import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.DatabaseMetaData;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DBConnection {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/products_db?createDatabaseIfNotExist=true";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = "root";
    private static final int INITIAL_POOL_SIZE = 10;

    private static DBConnection instance;
    private List<Connection> connectionPool;

    private DBConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connectionPool = new ArrayList<>(INITIAL_POOL_SIZE);
            for (int i = 0; i < INITIAL_POOL_SIZE; i++) {
                connectionPool.add(createConnection());
            }
        } catch (ClassNotFoundException | SQLException e) {
            // Close any connections that were successfully opened before the failure
            if (connectionPool != null) {
                for (Connection conn : connectionPool) {
                    try {
                        conn.close();
                    } catch (SQLException ex) {
                        // Ignore close errors during cleanup
                    }
                }
            }
            throw new RuntimeException("Error initializing connection pool", e);
        }
    }

    private Connection createConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
    }

    public static synchronized DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    public synchronized Connection getConnection() {
        Connection realConn;
        if (connectionPool.isEmpty()) {
            try {
                realConn = createConnection();
            } catch (SQLException e) {
                throw new RuntimeException("Error creating a new database connection", e);
            }
        } else {
            realConn = connectionPool.remove(connectionPool.size() - 1);
        }
        
        final Connection target = realConn;
        return (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(),
                new Class<?>[]{Connection.class},
                (proxy, method, args) -> {
                    if ("close".equals(method.getName())) {
                        releaseConnection(target);
                        return null;
                    }
                    return method.invoke(target, args);
                }
        );
    }

    public synchronized void releaseConnection(Connection connection) {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connectionPool.add(connection);
                }
            } catch (SQLException e) {
                // Ignore
            }
        }
    }

    public void initSchema() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS users (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "email VARCHAR(255) NOT NULL UNIQUE, " +
                "name VARCHAR(255) NOT NULL, " +
                "password VARCHAR(255) NOT NULL, " +
                "role VARCHAR(50) NOT NULL, " +
                "email_validated BOOLEAN DEFAULT FALSE" +
                ")";

        String createProfilesSQL = "CREATE TABLE IF NOT EXISTS profiles (" +
                "user_id BIGINT PRIMARY KEY, " +
                "location VARCHAR(255), " +
                "resume_base64 LONGTEXT, " +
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
                "employer VARCHAR(255), " +
                "location VARCHAR(255), " +
                "job_type VARCHAR(255), " +
                "deadline DATE" +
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

        String createApplicationsSQL = "CREATE TABLE IF NOT EXISTS applications (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "user_id BIGINT, " +
                "job_id BIGINT, " +
                "status VARCHAR(50), " +
                "applied_at TIMESTAMP, " +
                "reminder_date DATE, " +
                "UNIQUE KEY unique_user_job (user_id, job_id), " +
                "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE, " +
                "FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE" +
                ")";

        String createJobViewsSQL = "CREATE TABLE IF NOT EXISTS job_views (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "job_type VARCHAR(255) UNIQUE, " +
                "views INT DEFAULT 0" +
                ")";

        String createCounselorActivitySQL = "CREATE TABLE IF NOT EXISTS counselor_activity (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "counselor_id BIGINT, " +
                "action VARCHAR(255), " +
                "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (counselor_id) REFERENCES users(id) ON DELETE CASCADE" +
                ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("Connected to Database: " + metaData.getDatabaseProductName() + " " + metaData.getDatabaseProductVersion());

            stmt.execute(createTableSQL);
            stmt.execute(createProfilesSQL);
            stmt.execute(createEducationSQL);
            stmt.execute(createSkillsSQL);
            stmt.execute(createLanguagesSQL);

            stmt.execute(createJobsSQL);
            stmt.execute(createJobSkillsSQL);
            stmt.execute(createJobLanguagesSQL);

            stmt.execute(createApplicationsSQL);
            
            stmt.execute(createJobViewsSQL);
            stmt.execute(createCounselorActivitySQL);

            insertMockJobs(stmt);
        } catch (SQLException e) {
            throw new RuntimeException("Error initializing database schema", e);
        }
    }

    private void insertMockJobs(Statement stmt) throws SQLException {
        try (java.sql.ResultSet rs = stmt.executeQuery("SELECT count(*) FROM jobs")) {
            rs.next();
            if (rs.getInt(1) == 0) {
            stmt.execute("INSERT INTO jobs (title, description, employer, location, job_type, deadline) VALUES " +
                    "('Java Developer', 'Develop backend services', 'TechCorp', 'New York', 'Full-Time', '2026-12-31'), " +
                    "('Python Engineer', 'Data engineering tasks', 'DataInc', 'San Francisco', 'Contract', '2026-10-15'), " +
                    "('Bilingual CSR', 'Customer support in Spanish', 'GlobalReach', 'Remote', 'Part-Time', '2026-09-01')");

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
}
