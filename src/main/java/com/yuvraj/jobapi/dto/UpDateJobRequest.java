package com.yuvraj.jobapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpDateJobRequest {
    @Positive
    private int jobId;

    @NotBlank
    private String jobTitle;

    @NotBlank
    private String jobDescription;

    @NotNull
    @Positive
    private Double salary;

    @NotNull
    @Positive
    private Integer companyId;

    public UpDateJobRequest(){}

    //GetJobValue
    public int getJobId() {return jobId;}
    public String getJobTitle() {
        return jobTitle;
    }
    public String getJobDescription() {
        return jobDescription;
    }
    public Double getSalary() {
        return salary;
    }
    public Integer getCompanyId() {return companyId;}

    public void setJobId(int jobId) {this.jobId = jobId;}
    public void setJobTitle(String jobTitle) {this.jobTitle = jobTitle;}
    public void setJobDescription(String jobDescription) {this.jobDescription = jobDescription;}
    public void setSalary(Double salary) {this.salary = salary;}
    public void setCompanyId(Integer companyId) {this.companyId = companyId;}
}
