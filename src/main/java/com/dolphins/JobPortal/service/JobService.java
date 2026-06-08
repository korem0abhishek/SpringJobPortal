package com.dolphins.JobPortal.service;

import com.dolphins.JobPortal.model.Job;
import com.dolphins.JobPortal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public void saveJob(Job job) {
        job.setPostedDate(LocalDate.now());
        jobRepository.save(job);
    }
}