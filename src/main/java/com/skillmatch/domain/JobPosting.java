package com.skillmatch.domain;

import java.util.ArrayList;
import java.util.List;

public class JobPosting {
    private Long id;
    private String title;
    private String description;
    private String location;
    private String jobType;
    private List<String> requiredSkills;
    private List<String> requiredLanguages;

    public JobPosting() {
        this.requiredSkills = new ArrayList<>();
        this.requiredLanguages = new ArrayList<>();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }

    public List<String> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<String> requiredSkills) { this.requiredSkills = requiredSkills; }

    public List<String> getRequiredLanguages() { return requiredLanguages; }
    public void setRequiredLanguages(List<String> requiredLanguages) { this.requiredLanguages = requiredLanguages; }
}
