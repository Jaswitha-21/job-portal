package com.jobportal.config;

import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Autowired
    private UserService userService;

    @Autowired
    private JobService jobService;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // Create Employer
            User employer = new User();
            employer.setUsername("google");
            employer.setPassword("google123");
            employer.setEmail("jobs@google.com");
            employer.setRole("EMPLOYER");
            employer.setFullName("Google Careers");
            employer.setCompanyName("Google");
            employer.setLocation("California");
            userService.registerUser(employer);

            // Create Student
            User student = new User();
            student.setUsername("student");
            student.setPassword("student123");
            student.setEmail("student@example.com");
            student.setRole("STUDENT");
            student.setFullName("John Doe");
            userService.registerUser(student);

            // Post Jobs
            Job job1 = new Job();
            job1.setTitle("Software Engineer");
            job1.setDescription("Develop world-class applications using Java and Spring Boot.");
            job1.setSkillsRequired("Java, Spring Boot, MySQL");
            job1.setSalary(120000.0);
            job1.setLocation("Remote");
            job1.setCategory("Technology");
            jobService.postJob(job1, employer);

            Job job2 = new Job();
            job2.setTitle("UI/UX Designer");
            job2.setDescription("Create beautiful user interfaces and experiences for our products.");
            job2.setSkillsRequired("Figma, Adobe XD, CSS");
            job2.setSalary(95000.0);
            job2.setLocation("New York");
            job2.setCategory("Design");
            jobService.postJob(job2, employer);
        };
    }
}
