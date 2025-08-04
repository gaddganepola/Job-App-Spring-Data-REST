package com.ddg.SpringDataRESTDemo.repo;

import com.ddg.SpringDataRESTDemo.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {
}
