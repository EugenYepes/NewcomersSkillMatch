package com.skillmatch.service;

import com.skillmatch.repository.AnalyticsRepository;

import java.util.List;
import java.util.Map;

public class AnalyticsService {
    private final AnalyticsRepository analyticsRepository;

    public AnalyticsService(AnalyticsRepository analyticsRepository) {
        this.analyticsRepository = analyticsRepository;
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
