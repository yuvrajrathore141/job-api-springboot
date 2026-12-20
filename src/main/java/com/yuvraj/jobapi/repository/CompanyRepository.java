
package com.yuvraj.jobapi.repository;

import com.yuvraj.jobapi.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Integer> {
}
