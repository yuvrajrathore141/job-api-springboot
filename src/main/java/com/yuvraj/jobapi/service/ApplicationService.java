package com.yuvraj.jobapi.service;

import com.yuvraj.jobapi.dto.ApplicationResponse;
import com.yuvraj.jobapi.dto.CreateApplicationRequest;
import com.yuvraj.jobapi.dto.UpdateApplicationStatusRequest;
import com.yuvraj.jobapi.exception.ApplicationNotFoundException;
import com.yuvraj.jobapi.exception.JobNotFoundException;
import com.yuvraj.jobapi.model.Application;
import com.yuvraj.jobapi.model.ApplicationStatus;
import com.yuvraj.jobapi.model.Job;
import com.yuvraj.jobapi.repository.ApplicationRepository;
import com.yuvraj.jobapi.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
    }

    /** Submits a new application for an existing job with initial status APPLIED. */
    @Transactional
    public ApplicationResponse applyForJob(CreateApplicationRequest request) {
        Job job = findJobOrThrow(request.getJobId());

        Application application = new Application();
        application.setApplicantName(request.getApplicantName());
        application.setApplicantEmail(request.getApplicantEmail());
        application.setStatus(ApplicationStatus.APPLIED);
        application.setJob(job);

        Application saved = applicationRepository.save(application);
        return toApplicationResponse(saved);
    }

    /** Returns all job applications. */
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getAllApplications() {
        return applicationRepository.findAll()
                .stream()
                .map(this::toApplicationResponse)
                .toList();
    }

    /** Finds a single application by ID or throws ApplicationNotFoundException. */
    @Transactional(readOnly = true)
    public ApplicationResponse getApplicationById(int id) {
        Application application = findApplicationOrThrow(id);
        return toApplicationResponse(application);
    }

    /** Returns all applications submitted for a specific job. */
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getApplicationsByJobId(int jobId) {
        findJobOrThrow(jobId);
        return applicationRepository.findByJob_JobId(jobId)
                .stream()
                .map(this::toApplicationResponse)
                .toList();
    }

    /** Updates the status of an existing application. */
    @Transactional
    public ApplicationResponse updateApplicationStatus(int id, UpdateApplicationStatusRequest request) {
        Application application = findApplicationOrThrow(id);
        application.setStatus(request.getStatus());

        Application updated = applicationRepository.save(application);
        return toApplicationResponse(updated);
    }

    /** Deletes an application by ID. */
    @Transactional
    public void deleteApplicationById(int id) {
        Application application = findApplicationOrThrow(id);
        applicationRepository.delete(application);
    }

    private Job findJobOrThrow(int jobId) {
        return jobRepository.findById(jobId)
                .orElseThrow(() -> new JobNotFoundException("Job not found with id " + jobId));
    }

    private Application findApplicationOrThrow(int id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ApplicationNotFoundException("Application not found with id " + id));
    }

    private ApplicationResponse toApplicationResponse(Application application) {
        ApplicationResponse response = new ApplicationResponse();
        response.setApplicationId(application.getApplicationId());
        response.setApplicantName(application.getApplicantName());
        response.setApplicantEmail(application.getApplicantEmail());
        response.setStatus(application.getStatus());
        response.setAppliedAt(application.getAppliedAt());

        Job job = application.getJob();
        if (job != null) {
            response.setJobId(job.getJobId());
            response.setJobTitle(job.getJobTitle());
            if (job.getCompany() != null) {
                response.setCompanyName(job.getCompany().getCompanyName());
            }
        }

        return response;
    }
}
