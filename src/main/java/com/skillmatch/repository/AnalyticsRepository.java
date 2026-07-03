package com.skillmatch.repository;

import com.skillmatch.domain.ClientProgressDTO;

import java.util.List;
import java.util.Map;

public interface AnalyticsRepository {
    void logJobTypeView(String jobType);
    Map<String, Integer> getMostViewedJobTypes();
    void logCounselorActivity(Long counselorId, String action);
    List<String> getCounselorActivities();
}
