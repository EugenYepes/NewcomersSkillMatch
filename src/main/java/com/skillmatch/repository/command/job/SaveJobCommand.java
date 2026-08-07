package com.skillmatch.repository.command.job;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Command Bean: persists a new job posting along with its required skills and languages.
 */
public class SaveJobCommand implements DAOCommand<Void> {

    private final JobPosting job;

    public SaveJobCommand(JobPosting job) {
        this.job = job;
    }

    @Override
    public Void execute(Connection connection) throws SQLException {
        String sql = "INSERT INTO jobs (title, description, employer, location, job_type, deadline) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, job.getTitle());
            pstmt.setString(2, job.getDescription());
            pstmt.setString(3, job.getEmployer());
            pstmt.setString(4, job.getLocation());
            pstmt.setString(5, job.getJobType());
            pstmt.setDate(6, job.getDeadline());

            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    job.setId(rs.getLong(1));
                }
            }

            // Insert skills
            if (job.getRequiredSkills() != null && !job.getRequiredSkills().isEmpty()) {
                String skillSql = "INSERT INTO job_skills (job_id, skill) VALUES (?, ?)";
                try (PreparedStatement skillStmt = connection.prepareStatement(skillSql)) {
                    for (String skill : job.getRequiredSkills()) {
                        skillStmt.setLong(1, job.getId());
                        skillStmt.setString(2, skill.trim());
                        skillStmt.addBatch();
                    }
                    skillStmt.executeBatch();
                }
            }

            // Insert languages
            if (job.getRequiredLanguages() != null && !job.getRequiredLanguages().isEmpty()) {
                String langSql = "INSERT INTO job_languages (job_id, language) VALUES (?, ?)";
                try (PreparedStatement langStmt = connection.prepareStatement(langSql)) {
                    for (String lang : job.getRequiredLanguages()) {
                        langStmt.setLong(1, job.getId());
                        langStmt.setString(2, lang.trim());
                        langStmt.addBatch();
                    }
                    langStmt.executeBatch();
                }
            }
        }
        return null;
    }
}
