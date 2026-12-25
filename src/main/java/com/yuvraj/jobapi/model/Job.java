package com.yuvraj.jobapi.model;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
public class Job {

        @Id
        @GeneratedValue(strategy=GenerationType.IDENTITY)
        private int jobId;
        private String jobTitle;
        private String jobDescription;
        private Double salary;

        @ManyToOne
        @JoinColumn(name = "company_id")
        private Company company;

        @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<Application> applications = new ArrayList<>();

        public Job() {}

        //GetJobValue
        public int getJobId() {
            return jobId;
        }
        public String getJobTitle() {
            return jobTitle;
        }
        public String getJobDescription() {
            return jobDescription;
        }
        public Double getSalary() {
            return salary;
        }
        public Company getCompany() {
            return company;
        }
        public List<Application> getApplications() {
            return applications;
        }


        //SetJobValue
        public void setJobId(Integer id) {
            this.jobId = id;
        }
        public void setJobTitle(String title) {
            this.jobTitle = title;
        }
        public void setJobDescription(String description) {
            this.jobDescription = description;
        }
        public void setSalary(Double salary) {
            this.salary = salary;
        }
        public void setCompany(Company company) {
            this.company = company;
        }
        public void setApplications(List<Application> applications) {
            this.applications = applications;
        }


        @Override
        public String toString() {
            return "ID: " + jobId + " Title: " + jobTitle + " Description: " + jobDescription +" Salary: " + salary + " Company: " + company;
        }
}
