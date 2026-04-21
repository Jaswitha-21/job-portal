package com.jobportal.controller;

import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RequestMapping("/student")
public class SeekerController {
    @Autowired
    private JobService jobService;
    @Autowired
    private UserService userService;
    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User student = userService.findByUsername(auth.getName()).orElseThrow();
        model.addAttribute("jobs", jobService.getAllJobs());
        model.addAttribute("myApplications", applicationService.getApplicationsByApplicant(student));
        return "dashboard-student";
    }

    @PostMapping("/apply/{jobId}")
    public String apply(@PathVariable Long jobId, @RequestParam("resume") MultipartFile resume, Authentication auth, Model model) {
        User student = userService.findByUsername(auth.getName()).orElseThrow();
        Job job = jobService.getJobById(jobId).orElseThrow();
        try {
            applicationService.applyForJob(job, student, resume);
        } catch (IOException e) {
            model.addAttribute("error", "Failed to upload resume");
            return "redirect:/student/dashboard?error";
        } catch (RuntimeException e) {
            return "redirect:/student/dashboard?alreadyApplied";
        }
        return "redirect:/student/dashboard?success";
    }
}
