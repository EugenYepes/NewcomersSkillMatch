package com.skillmatch.repository;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.repository.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JobRepositoryImpl implements JobRepository {

	@Override
	public List<JobPosting> findFilteredJobs(String location, String jobType, String language) {
		List<JobPosting> jobs = new ArrayList<>();
		Connection conn = DBConnection.getInstance().getConnection();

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

		try (PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
			int paramIdx = 1;
			if (language != null && !language.trim().isEmpty()) {
				pstmt.setString(paramIdx++, language.trim());
			}
			if (location != null && !location.trim().isEmpty()) {
				pstmt.setString(paramIdx++, location.trim());
			}
			if (jobType != null && !jobType.trim().isEmpty()) {
				pstmt.setString(paramIdx++, jobType.trim());
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					JobPosting job = new JobPosting();
					job.setId(rs.getLong("id"));
					job.setTitle(rs.getString("title"));
					job.setDescription(rs.getString("description"));
					job.setEmployer(rs.getString("employer"));
					job.setLocation(rs.getString("location"));
					job.setJobType(rs.getString("job_type"));
					job.setDeadline(rs.getDate("deadline"));

					loadJobSkillsAndLanguages(conn, job);
					jobs.add(job);
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error finding filtered jobs", e);
		}
		return jobs;
	}

	private void loadJobSkillsAndLanguages(Connection conn, JobPosting job) throws SQLException {
		// Load skills
		String skillSql = "SELECT skill FROM job_skills WHERE job_id = ?";
		try (PreparedStatement pstmt = conn.prepareStatement(skillSql)) {
			pstmt.setLong(1, job.getId());
			try (ResultSet rs = pstmt.executeQuery()) {
				List<String> skills = new ArrayList<>();
				while (rs.next()) {
					skills.add(rs.getString("skill"));
				}
				job.setRequiredSkills(skills);
			}
		}

		// Load languages
		String langSql = "SELECT language FROM job_languages WHERE job_id = ?";
		try (PreparedStatement pstmt = conn.prepareStatement(langSql)) {
			pstmt.setLong(1, job.getId());
			try (ResultSet rs = pstmt.executeQuery()) {
				List<String> langs = new ArrayList<>();
				while (rs.next()) {
					langs.add(rs.getString("language"));
				}
				job.setRequiredLanguages(langs);
			}
		}
	}

	@Override
	public List<JobPosting> findAll() {
		return findFilteredJobs(null, null, null);
	}

	@Override
	public JobPosting findById(Long id) {
		Connection conn = DBConnection.getInstance().getConnection();
		String sql = "SELECT * FROM jobs WHERE id = ?";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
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

					loadJobSkillsAndLanguages(conn, job);
					return job;
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error finding job by ID", e);
		}
		return null;
	}

	@Override
	public void save(JobPosting job) {
		String sql = "INSERT INTO jobs (title, description, employer, location, job_type, deadline) VALUES (?, ?, ?, ?, ?, ?)";
		try {
			Connection conn = DBConnection.getInstance().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, job.getTitle());
			pstmt.setString(2, job.getDescription());
			pstmt.setString(3, job.getEmployer());
			pstmt.setString(4, job.getLocation());
			pstmt.setString(5, job.getJobType());
			pstmt.setDate(6, job.getDeadline());

			pstmt.executeUpdate();

			ResultSet rs = pstmt.getGeneratedKeys();
			if (rs.next()) {
				job.setId(rs.getLong(1));
			}

			// Insert skills
			if (job.getRequiredSkills() != null && !job.getRequiredSkills().isEmpty()) {
				String skillSql = "INSERT INTO job_skills (job_id, skill) VALUES (?, ?)";
				try (PreparedStatement skillStmt = conn.prepareStatement(skillSql)) {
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
				try (PreparedStatement langStmt = conn.prepareStatement(langSql)) {
					for (String lang : job.getRequiredLanguages()) {
						langStmt.setLong(1, job.getId());
						langStmt.setString(2, lang.trim());
						langStmt.addBatch();
					}
					langStmt.executeBatch();
				}
			}

		} catch (SQLException e) {
			throw new RuntimeException("Error saving job posting", e);
		}
	}
}
