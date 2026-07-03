package com.skillmatch.repository;

import com.skillmatch.domain.Application;

import java.sql.Date;
import java.util.List;

public interface ApplicationRepository {
    void save(Application application);
    void updateReminderDate(Long applicationId, Date reminderDate);
    List<Application> findByUserId(Long userId);
    boolean hasApplied(Long userId, Long jobId);
    int countByUserId(Long userId);
}
