package com.skillmatch.service;

import com.skillmatch.domain.Application;
import com.skillmatch.domain.ApplicationStatus;
import com.skillmatch.domain.JobPosting;
import com.skillmatch.repository.ApplicationRepository;
import com.skillmatch.repository.ApplicationRepositoryImpl;
import com.skillmatch.repository.JobRepository;
import com.skillmatch.repository.JobRepositoryImpl;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

public class ApplicationService {

    private ApplicationRepository applicationRepository;
    private JobRepository jobRepository;

    public ApplicationService() {
        this.applicationRepository = new ApplicationRepositoryImpl();
        this.jobRepository = new JobRepositoryImpl();
    }

    public boolean apply(Long userId, Long jobId) {
        if (applicationRepository.hasApplied(userId, jobId)) {
            return false;
        }

        Application app = new Application();
        app.setUserId(userId);
        app.setJobId(jobId);
        app.setStatus(ApplicationStatus.APPLIED);
        app.setAppliedAt(new Timestamp(System.currentTimeMillis()));

        applicationRepository.save(app);
        return true;
    }

    public void setReminder(Long applicationId, String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            applicationRepository.updateReminderDate(applicationId, null);
            return;
        }
        Date reminderDate = Date.valueOf(dateString);
        applicationRepository.updateReminderDate(applicationId, reminderDate);
    }

    public List<Application> getUserApplications(Long userId) {
        List<Application> applications = applicationRepository.findByUserId(userId);
        long currentTime = System.currentTimeMillis();
        for (Application app : applications) {
            JobPosting job = jobRepository.findById(app.getJobId());
            app.setJobPosting(job);
            
            if (app.getReminderDate() != null) {
                long diff = app.getReminderDate().getTime() - currentTime;
                app.setUpcomingReminder(diff > 0 && diff < 7L * 24 * 60 * 60 * 1000);
            }
        }
        return applications;
    }

    public boolean hasApplied(Long userId, Long jobId) {
        return applicationRepository.hasApplied(userId, jobId);
    }
}
