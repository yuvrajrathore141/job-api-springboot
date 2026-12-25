
package com.yuvraj.jobapi.service;

import com.yuvraj.jobapi.dto.AllJobResponse;
import com.yuvraj.jobapi.dto.CreateJobRequest;
import com.yuvraj.jobapi.dto.JobDetailResponse;
import com.yuvraj.jobapi.dto.UpDateJobRequest;
import com.yuvraj.jobapi.exception.CompanyNotFoundException;
import com.yuvraj.jobapi.exception.JobNotFoundException;
import com.yuvraj.jobapi.model.Job;
import com.yuvraj.jobapi.model.Company;
import com.yuvraj.jobapi.repository.JobRepository;
import com.yuvraj.jobapi.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;

    public JobService(
            JobRepository jobRepository,
            CompanyRepository companyRepository) {

        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
    }

    // Get All Jobs
    public Page<AllJobResponse> getAllJobs(
            Pageable pageable, String search) {

        if (search == null || search.isBlank()) {
            return jobRepository.findAll(pageable)
                    .map(this::toGetAllJobs);
        }

        return jobRepository
                .findByCompany_CompanyNameContainingIgnoreCase(
                        search, pageable)
                .map(this::toGetAllJobs);
    }

    // Convert Job to AllJobResponse
    public AllJobResponse toGetAllJobs(Job job) {

        AllJobResponse response = new AllJobResponse();

        response.setJobId(job.getJobId());
        response.setJobTitle(job.getJobTitle());
        response.setSalary(job.getSalary());
        response.setCompanyName(
                job.getCompany() != null ? job.getCompany().getCompanyName() : null);

        return response;
    }

    // Convert Job to JobDetailResponse
    public JobDetailResponse tojobDetailResponse(Job job) {

        JobDetailResponse response = new JobDetailResponse();

        response.setJobId(job.getJobId());
        response.setJobTitle(job.getJobTitle());
        response.setJobDescription(job.getJobDescription());
        response.setSalary(job.getSalary());

        response.setCompanyName(
                job.getCompany() != null ? job.getCompany().getCompanyName() : null);

        response.setCompanyAddress(
                job.getCompany() != null ? job.getCompany().getCompanyAddress() : null);

        return response;
    }

    // Convert CreateJobRequest to Job
    public Job tocreateJob(CreateJobRequest request) {

        Job job = new Job();

        job.setJobTitle(request.getJobTitle());
        job.setJobDescription(request.getJobDescription());
        job.setSalary(request.getSalary());

        Company company = companyRepository
                .findById(request.getCompanyId())
                .orElseThrow(() ->
                        new CompanyNotFoundException(
                                "Company not found with id "
                                        + request.getCompanyId()));

        job.setCompany(company);

        return job;
    }

    // Add Job
    public JobDetailResponse addJob(CreateJobRequest request) {

        Job job = tocreateJob(request);

        Job savedJob = jobRepository.save(job);

        return tojobDetailResponse(savedJob);
    }

    // Find Job By ID
    public JobDetailResponse findById(Integer id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException(
                                "Job not found with id " + id));

        return tojobDetailResponse(job);
    }

    // Delete Job By ID
    public Boolean deleteJobById(int id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException(
                                "Job not found with id " + id));

        jobRepository.delete(job);

        return true;
    }

    // Update Job
    public Boolean updateJob(UpDateJobRequest request) {

        Job existingJob = jobRepository.findById(
                        request.getJobId())
                .orElseThrow(() ->
                        new JobNotFoundException(
                                "Job not found with id "
                                        + request.getJobId()));

        Company company = companyRepository.findById(
                        request.getCompanyId())
                .orElseThrow(() ->
                        new CompanyNotFoundException(
                                "Company not found with id "
                                        + request.getCompanyId()));

        existingJob.setJobTitle(request.getJobTitle());
        existingJob.setJobDescription(
                request.getJobDescription());
        existingJob.setSalary(request.getSalary());
        existingJob.setCompany(company);

        jobRepository.save(existingJob);

        return true;
    }
}
