package com.skillmatch.service;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.repository.JobRepository;

import java.util.List;

public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<JobPosting> getAllJobs() {
        return jobRepository.findAll();
    }

    public void createJob(JobPosting job) {
        jobRepository.save(job);
    }
}
