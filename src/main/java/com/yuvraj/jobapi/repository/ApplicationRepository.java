package com.yuvraj.jobapi.repository;

import com.yuvraj.jobapi.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    List<Application> findByJob_JobId(int jobId);
}
