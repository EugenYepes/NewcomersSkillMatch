package com.skillmatch.repository;

import com.skillmatch.repository.command.DAOCommand;
import com.skillmatch.repository.command.analytics.*;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class AnalyticsRepositoryImpl implements AnalyticsRepository {

    @Override
    public void logJobTypeView(String jobType) {
        executeSilently(new LogJobTypeViewCommand(jobType));
    }

    @Override
    public Map<String, Integer> getMostViewedJobTypes() {
        return executeCommand(new GetMostViewedJobTypesCommand());
    }

    @Override
    public void logCounselorActivity(Long counselorId, String action) {
        executeSilently(new LogCounselorActivityCommand(counselorId, action));
    }

    @Override
    public List<String> getCounselorActivities() {
        return executeCommand(new GetCounselorActivitiesCommand());
    }

    /**
     * Executes a command that returns a result; throws on error.
     */
    private <T> T executeCommand(DAOCommand<T> command) {
        try (Connection conn = DBConnection.getInstance().getConnection()) {
            return command.execute(conn);
        } catch (SQLException e) {
            throw new RuntimeException("Database operation failed: " + command.getClass().getSimpleName(), e);
        }
    }

    /**
     * Executes a fire-and-forget command (logging); logs error without throwing
     * so that analytics failures never crash the main request flow.
     */
    private void executeSilently(DAOCommand<Void> command) {
        try (Connection conn = DBConnection.getInstance().getConnection()) {
            command.execute(conn);
        } catch (SQLException e) {
            System.err.println("[Analytics] Non-critical DB error in " +
                    command.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
