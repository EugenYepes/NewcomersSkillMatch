package com.skillmatch.repository.command.profile;

import com.skillmatch.domain.Profile;
import com.skillmatch.domain.ProfileBuilder;
import com.skillmatch.repository.command.DAOCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Command Bean: fetches a user profile, including education, skills, and languages.
 */
public class FindProfileByUserIdCommand implements DAOCommand<Profile> {

    private final Long userId;

    public FindProfileByUserIdCommand(Long userId) {
        this.userId = userId;
    }

    @Override
    public Profile execute(Connection connection) throws SQLException {
        ProfileBuilder builder = new ProfileBuilder().withUserId(userId);
        boolean found = false;

        // 1. Fetch Profile
        String profileSql = "SELECT location, resume_base64 FROM profiles WHERE user_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(profileSql)) {
            pstmt.setLong(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    found = true;
                    builder.withLocation(rs.getString("location"));
                    builder.withResumeBase64(rs.getString("resume_base64"));
                }
            }
        }

        if (!found) {
            return null;
        }

        // 1.5 Fetch Education
        List<String> educations = new ArrayList<>();
        String eduSql = "SELECT education FROM user_education WHERE user_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(eduSql)) {
            pstmt.setLong(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    educations.add(rs.getString("education"));
                }
            }
        }
        builder.withEducation(educations);

        // 2. Fetch Skills
        List<String> skills = new ArrayList<>();
        String skillSql = "SELECT skill FROM user_skills WHERE user_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(skillSql)) {
            pstmt.setLong(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    skills.add(rs.getString("skill"));
                }
            }
        }
        builder.withSkills(skills);

        // 3. Fetch Languages
        List<String> languages = new ArrayList<>();
        String langSql = "SELECT language FROM user_languages WHERE user_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(langSql)) {
            pstmt.setLong(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    languages.add(rs.getString("language"));
                }
            }
        }
        builder.withLanguages(languages);

        return builder.build();
    }
}
