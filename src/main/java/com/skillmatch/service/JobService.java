package com.skillmatch.service;

import com.skillmatch.domain.JobPosting;
import com.skillmatch.repository.JobRepository;
import com.skillmatch.repository.JobRepositoryImpl;

import java.util.List;

public class JobService {
    private JobRepository jobRepository;

    public JobService() {
        this.jobRepository = new JobRepositoryImpl();
    }

    public List<JobPosting> getAllJobs() {
        return jobRepository.findAll();
    }

    public void createJob(JobPosting job) {
        jobRepository.save(job);
    }
}
