package com.skillmatch.domain;

import java.sql.Timestamp;
import java.sql.Date;

public class Application {
    private Long id;
    private Long userId;
    private Long jobId;
    private ApplicationStatus status;
    private Timestamp appliedAt;
    private Date reminderDate;
    
    // Transient field for UI convenience
    private JobPosting jobPosting;
    private boolean upcomingReminder;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }

    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }

    public Timestamp getAppliedAt() { return appliedAt; }
    public void setAppliedAt(Timestamp appliedAt) { this.appliedAt = appliedAt; }

    public Date getReminderDate() { return reminderDate; }
    public void setReminderDate(Date reminderDate) { this.reminderDate = reminderDate; }

    public JobPosting getJobPosting() { return jobPosting; }
    public void setJobPosting(JobPosting jobPosting) { this.jobPosting = jobPosting; }

    public boolean isUpcomingReminder() { return upcomingReminder; }
    public void setUpcomingReminder(boolean upcomingReminder) { this.upcomingReminder = upcomingReminder; }
}
