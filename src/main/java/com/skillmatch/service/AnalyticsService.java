package com.skillmatch.service;

import com.skillmatch.repository.AnalyticsRepository;
import com.skillmatch.repository.AnalyticsRepositoryImpl;

import java.util.List;
import java.util.Map;

public class AnalyticsService {
    private AnalyticsRepository analyticsRepository;

    public AnalyticsService() {
        this.analyticsRepository = new AnalyticsRepositoryImpl();
    }

    public void logJobTypeView(String jobType) {
        analyticsRepository.logJobTypeView(jobType);
    }

    public Map<String, Integer> getMostViewedJobTypes() {
        return analyticsRepository.getMostViewedJobTypes();
    }

    public void logCounselorActivity(Long counselorId, String action) {
        analyticsRepository.logCounselorActivity(counselorId, action);
    }

    public List<String> getCounselorActivities() {
        return analyticsRepository.getCounselorActivities();
    }
}
