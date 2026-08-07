package com.skillmatch.domain;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class JobPosting {
	private Long id;
	private String title;
	private String description;
	private String employer;
	private String location;
	private String jobType;
	private Date deadline;
	private List<String> requiredSkills;
	private List<String> requiredLanguages;

	public JobPosting() {
		this.requiredSkills = new ArrayList<>();
		this.requiredLanguages = new ArrayList<>();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getEmployer() {
		return employer;
	}

	public void setEmployer(String employer) {
		this.employer = employer;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public Date getDeadline() {
		return deadline;
	}

	public void setDeadline(Date deadline) {
		this.deadline = deadline;
	}

	public List<String> getRequiredSkills() {
		return requiredSkills;
	}

	public void setRequiredSkills(List<String> requiredSkills) {
		this.requiredSkills = requiredSkills;
	}

	public List<String> getRequiredLanguages() {
		return requiredLanguages;
	}

	public void setRequiredLanguages(List<String> requiredLanguages) {
		this.requiredLanguages = requiredLanguages;
	}

	/** Convenience getter for JSTL EL — returns skills as a comma-separated string. */
	public String getRequiredSkillsFormatted() {
		return requiredSkills != null ? String.join(", ", requiredSkills) : "";
	}

	/** Convenience getter for JSTL EL — returns languages as a comma-separated string. */
	public String getRequiredLanguagesFormatted() {
		return requiredLanguages != null ? String.join(", ", requiredLanguages) : "";
	}
}
