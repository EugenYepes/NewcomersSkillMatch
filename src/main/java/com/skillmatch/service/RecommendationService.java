package com.skillmatch.service;

import com.skillmatch.domain.*;
import com.skillmatch.repository.JobRepository;
import com.skillmatch.repository.JobRepositoryImpl;
import com.skillmatch.repository.ProfileRepository;
import com.skillmatch.repository.ProfileRepositoryImpl;

import java.util.List;

public class RecommendationService {

    private JobRepository jobRepository;
    private ProfileRepository profileRepository;

    public RecommendationService() {
        this.jobRepository = new JobRepositoryImpl();
        this.profileRepository = new ProfileRepositoryImpl();
    }

    public List<JobPosting> getRecommendations(Long targetUserId, String strategyType, String filterLoc, String filterType, String filterLang) {
        Profile profile = null;
        if (targetUserId != null) {
            profile = profileRepository.findByUserId(targetUserId);
        }
        
        // Fetch base filtered jobs
        List<JobPosting> availableJobs = jobRepository.findFilteredJobs(filterLoc, filterType, filterLang);
        
        // Select Strategy
        RecommendationStrategy strategy;
        if ("LOCATION".equalsIgnoreCase(strategyType)) {
            strategy = new LocationBasedStrategy();
        } else {
            // Default to SkillBased
            strategy = new SkillBasedStrategy();
        }
        
        RecommendationEngine engine = new RecommendationEngine(strategy);
        return engine.executeStrategy(profile, availableJobs);
    }
}
