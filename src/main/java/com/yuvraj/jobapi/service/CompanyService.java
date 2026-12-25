package com.yuvraj.jobapi.service;

import com.yuvraj.jobapi.dto.AllJobResponse;
import com.yuvraj.jobapi.dto.CompanyResponse;
import com.yuvraj.jobapi.dto.CreateCompanyRequest;
import com.yuvraj.jobapi.dto.UpdateCompanyRequest;
import com.yuvraj.jobapi.exception.CompanyNotFoundException;
import com.yuvraj.jobapi.model.Company;
import com.yuvraj.jobapi.model.Job;
import com.yuvraj.jobapi.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    /** Creates and persists a new company, returning its response DTO. */
    @Transactional
    public CompanyResponse addCompany(CreateCompanyRequest request) {
        Company company = new Company();
        company.setCompanyName(request.getCompanyName());
        company.setCompanyAddress(request.getCompanyAddress());

        Company savedCompany = companyRepository.save(company);
        return toCompanyResponse(savedCompany);
    }

    /** Returns all companies along with their associated job summaries. */
    @Transactional(readOnly = true)
    public List<CompanyResponse> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(this::toCompanyResponse)
                .toList();
    }

    /** Finds a company by ID or throws CompanyNotFoundException. */
    @Transactional(readOnly = true)
    public CompanyResponse findCompanyById(Integer id) {
        Company company = findCompanyOrThrow(id);
        return toCompanyResponse(company);
    }

    /** Updates an existing company's name and address. */
    @Transactional
    public CompanyResponse updateCompany(UpdateCompanyRequest request) {
        Company existingCompany = findCompanyOrThrow(request.getCompanyId());
        existingCompany.setCompanyName(request.getCompanyName());
        existingCompany.setCompanyAddress(request.getCompanyAddress());

        Company updatedCompany = companyRepository.save(existingCompany);
        return toCompanyResponse(updatedCompany);
    }

    /** Deletes a company and cascades deletion to all associated jobs. */
    @Transactional
    public void deleteCompanyById(int id) {
        Company company = findCompanyOrThrow(id);
        companyRepository.delete(company);
    }

    private Company findCompanyOrThrow(int id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new CompanyNotFoundException("Company not found with id " + id));
    }

    private CompanyResponse toCompanyResponse(Company company) {
        CompanyResponse response = new CompanyResponse();
        response.setCompanyId(company.getCompanyId());
        response.setCompanyName(company.getCompanyName());
        response.setCompanyAddress(company.getCompanyAddress());

        List<AllJobResponse> jobSummaries = company.getJobs()
                .stream()
                .map(job -> toJobSummary(job, company.getCompanyName()))
                .toList();
        response.setJobs(jobSummaries);

        return response;
    }

    private AllJobResponse toJobSummary(Job job, String companyName) {
        AllJobResponse summary = new AllJobResponse();
        summary.setJobId(job.getJobId());
        summary.setJobTitle(job.getJobTitle());
        summary.setSalary(job.getSalary());
        summary.setCompanyName(companyName);
        return summary;
    }
}
