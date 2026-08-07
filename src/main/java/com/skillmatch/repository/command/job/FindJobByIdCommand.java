package com.skillmatch.repository.command.job;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Command Bean: retrieves a single job posting by its primary key,
 * including its associated skills and languages.
 */
public class FindJobByIdCommand implements DAOCommand<JobPosting> {

    private final Long id;

    public FindJobByIdCommand(Long id) {
        this.id = id;
    }

    @Override
    public JobPosting execute(Connection connection) throws SQLException {
        String sql = "SELECT * FROM jobs WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    JobPosting job = new JobPosting();
                    job.setId(rs.getLong("id"));
                    job.setTitle(rs.getString("title"));
                    job.setDescription(rs.getString("description"));
                    job.setEmployer(rs.getString("employer"));
                    job.setLocation(rs.getString("location"));
                    job.setJobType(rs.getString("job_type"));
                    job.setDeadline(rs.getDate("deadline"));
                    loadSkillsAndLanguages(connection, job);
                    return job;
                }
            }
        }
        return null;
    }

    private void loadSkillsAndLanguages(Connection connection, JobPosting job) throws SQLException {
        String skillSql = "SELECT skill FROM job_skills WHERE job_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(skillSql)) {
            pstmt.setLong(1, job.getId());
            try (ResultSet rs = pstmt.executeQuery()) {
                List<String> skills = new ArrayList<>();
                while (rs.next()) skills.add(rs.getString("skill"));
                job.setRequiredSkills(skills);
            }
        }

        String langSql = "SELECT language FROM job_languages WHERE job_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(langSql)) {
            pstmt.setLong(1, job.getId());
            try (ResultSet rs = pstmt.executeQuery()) {
                List<String> langs = new ArrayList<>();
                while (rs.next()) langs.add(rs.getString("language"));
                job.setRequiredLanguages(langs);
            }
        }
    }
}
