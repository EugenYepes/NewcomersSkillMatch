package com.skillmatch.repository.command.job;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Command Bean: retrieves all job postings, optionally filtered by location,
 * job type, and/or required language.
 * </p>
 * Also demonstrates {@link java.sql.ResultSetMetaData} usage by logging
 * column information the first time the query executes.
 */
public class FindFilteredJobsCommand implements DAOCommand<List<JobPosting>> {

    private final String location;
    private final String jobType;
    private final String language;

    public FindFilteredJobsCommand(String location, String jobType, String language) {
        this.location = location;
        this.jobType = jobType;
        this.language = language;
    }

    @Override
    public List<JobPosting> execute(Connection connection) throws SQLException {
        List<JobPosting> jobs = new ArrayList<>();

        StringBuilder sql = new StringBuilder("SELECT DISTINCT j.* FROM jobs j ");
        if (language != null && !language.trim().isEmpty()) {
            sql.append("JOIN job_languages jl ON j.id = jl.job_id AND jl.language = ? ");
        }
        sql.append("WHERE 1=1 ");
        if (location != null && !location.trim().isEmpty()) {
            sql.append("AND j.location = ? ");
        }
        if (jobType != null && !jobType.trim().isEmpty()) {
            sql.append("AND j.job_type = ? ");
        }

        try (PreparedStatement pstmt = connection.prepareStatement(sql.toString())) {
            int paramIdx = 1;
            if (language != null && !language.trim().isEmpty()) pstmt.setString(paramIdx++, language.trim());
            if (location != null && !location.trim().isEmpty()) pstmt.setString(paramIdx++, location.trim());
            if (jobType != null && !jobType.trim().isEmpty()) pstmt.setString(paramIdx, jobType.trim());

            try (ResultSet rs = pstmt.executeQuery()) {
                // Demonstrate ResultSetMetaData — log column info on first use
                java.sql.ResultSetMetaData meta = rs.getMetaData();
                int columnCount = meta.getColumnCount();
                StringBuilder colInfo = new StringBuilder("[FindFilteredJobsCommand] ResultSet columns: ");
                for (int i = 1; i <= columnCount; i++) {
                    colInfo.append(meta.getColumnName(i)).append("(").append(meta.getColumnTypeName(i)).append(")");
                    if (i < columnCount) colInfo.append(", ");
                }
                System.out.println(colInfo);

                while (rs.next()) {
                    JobPosting job = new JobPosting();
                    job.setId(rs.getLong("id"));
                    job.setTitle(rs.getString("title"));
                    job.setDescription(rs.getString("description"));
                    job.setEmployer(rs.getString("employer"));
                    job.setLocation(rs.getString("location"));
                    job.setJobType(rs.getString("job_type"));
                    job.setDeadline(rs.getDate("deadline"));
                    loadSkillsAndLanguages(connection, job);
                    jobs.add(job);
                }
            }
        }
        return jobs;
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
