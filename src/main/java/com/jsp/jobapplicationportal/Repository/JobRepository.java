package com.jsp.jobapplicationportal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.jobapplicationportal.Model.Job;

@Repository
public interface JobRepository extends JpaRepository<Job,Long>{

}
