package com.skillmatch.repository;

import com.skillmatch.domain.Application;
import com.skillmatch.repository.command.DAOCommand;
import com.skillmatch.repository.command.application.*;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class ApplicationRepositoryImpl implements ApplicationRepository {

    @Override
    public void save(Application application) {
        executeCommand(new SaveApplicationCommand(application));
    }

    @Override
    public void updateReminderDate(Long applicationId, Date reminderDate) {
        executeCommand(new UpdateReminderDateCommand(applicationId, reminderDate));
    }

    @Override
    public List<Application> findByUserId(Long userId) {
        return executeCommand(new FindApplicationsByUserIdCommand(userId));
    }

    @Override
    public boolean hasApplied(Long userId, Long jobId) {
        return executeCommand(new HasAppliedCommand(userId, jobId));
    }

    @Override
    public int countByUserId(Long userId) {
        return executeCommand(new CountApplicationsByUserIdCommand(userId));
    }

    private <T> T executeCommand(DAOCommand<T> command) {
        try (Connection conn = DBConnection.getInstance().getConnection()) {
            return command.execute(conn);
        } catch (SQLException e) {
            throw new RuntimeException("Database operation failed: " + command.getClass().getSimpleName(), e);
        }
    }
}
