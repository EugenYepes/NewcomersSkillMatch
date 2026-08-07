package com.skillmatch.repository;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.repository.command.DAOCommand;
import com.skillmatch.repository.command.job.*;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class JobRepositoryImpl implements JobRepository {

    @Override
    public List<JobPosting> findFilteredJobs(String location, String jobType, String language) {
        return executeCommand(new FindFilteredJobsCommand(location, jobType, language));
    }

    @Override
    public List<JobPosting> findAll() {
        return executeCommand(new FindFilteredJobsCommand(null, null, null));
    }

    @Override
    public JobPosting findById(Long id) {
        return executeCommand(new FindJobByIdCommand(id));
    }

    @Override
    public void save(JobPosting job) {
        executeCommand(new SaveJobCommand(job));
    }

    private <T> T executeCommand(DAOCommand<T> command) {
        try (Connection conn = DBConnection.getInstance().getConnection()) {
            return command.execute(conn);
        } catch (SQLException e) {
            throw new RuntimeException("Database operation failed: " + command.getClass().getSimpleName(), e);
        }
    }
}
