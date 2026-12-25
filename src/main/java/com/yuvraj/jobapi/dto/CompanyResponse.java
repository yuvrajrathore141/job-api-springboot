package com.yuvraj.jobapi.dto;

import java.util.List;

public class CompanyResponse {

    private int companyId;
    private String companyName;
    private String companyAddress;
    private List<AllJobResponse> jobs;

    public CompanyResponse() {}

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }

    public List<AllJobResponse> getJobs() {
        return jobs;
    }

    public void setJobs(List<AllJobResponse> jobs) {
        this.jobs = jobs;
    }
}
