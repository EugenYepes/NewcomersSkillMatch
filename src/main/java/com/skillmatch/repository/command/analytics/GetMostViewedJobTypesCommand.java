package com.skillmatch.repository.command.analytics;

import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * Command Bean: gets the most viewed job types.
 */
public class GetMostViewedJobTypesCommand implements DAOCommand<Map<String, Integer>> {

    @Override
    public Map<String, Integer> execute(Connection connection) throws SQLException {
        Map<String, Integer> views = new HashMap<>();
        String sql = "SELECT job_type, views FROM job_views ORDER BY views DESC";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                views.put(rs.getString("job_type"), rs.getInt("views"));
            }
        }
        return views;
    }
}
