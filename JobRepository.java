package com.jobportal.repository;

import com.jobportal.model.Job;
import com.jobportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByCategory(String category);
    List<Job> findByLocation(String location);
    List<Job> findByTitleContainingIgnoreCase(String title);
    List<Job> findByEmployer(User employer);
}
