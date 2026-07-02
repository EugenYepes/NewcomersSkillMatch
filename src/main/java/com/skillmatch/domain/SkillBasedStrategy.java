package com.skillmatch.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SkillBasedStrategy implements RecommendationStrategy {

    @Override
    public List<JobPosting> recommend(Profile profile, List<JobPosting> availableJobs) {
        if (profile == null || profile.getSkills() == null || profile.getSkills().isEmpty()) {
            return new ArrayList<>(availableJobs);
        }

        List<JobPosting> result = new ArrayList<>(availableJobs);
        
        // Sort jobs by the number of matching skills (descending order)
        result.sort(new Comparator<JobPosting>() {
            @Override
            public int compare(JobPosting j1, JobPosting j2) {
                int match1 = countMatchingSkills(profile.getSkills(), j1.getRequiredSkills());
                int match2 = countMatchingSkills(profile.getSkills(), j2.getRequiredSkills());
                return Integer.compare(match2, match1); // descending
            }
        });
        
        return result;
    }

    private int countMatchingSkills(List<String> profileSkills, List<String> jobSkills) {
        if (jobSkills == null || jobSkills.isEmpty()) return 0;
        int count = 0;
        for (String js : jobSkills) {
            for (String ps : profileSkills) {
                if (js.equalsIgnoreCase(ps.trim())) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}
