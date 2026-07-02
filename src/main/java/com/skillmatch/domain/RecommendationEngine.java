package com.skillmatch.domain;

import java.util.List;

public class RecommendationEngine {
    
    private RecommendationStrategy strategy;
    
    public RecommendationEngine(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public List<JobPosting> executeStrategy(Profile profile, List<JobPosting> availableJobs) {
        if (strategy == null) {
            throw new IllegalStateException("Strategy not set");
        }
        return strategy.recommend(profile, availableJobs);
    }
}
