package com.jobportal.controller;

import com.jobportal.model.Application;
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

import java.util.List;

@Controller
@RequestMapping("/employer")
public class JobController {
    @Autowired
    private JobService jobService;
    @Autowired
    private UserService userService;
    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User employer = userService.findByUsername(auth.getName()).orElseThrow();
        model.addAttribute("jobs", jobService.getJobsByEmployer(employer));
        return "dashboard-employer";
    }

    @GetMapping("/post-job")
    public String postJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "post-job";
    }

    @PostMapping("/post-job")
    public String postJob(@ModelAttribute Job job, Authentication auth) {
        User employer = userService.findByUsername(auth.getName()).orElseThrow();
        jobService.postJob(job, employer);
        return "redirect:/employer/dashboard";
    }

    @GetMapping("/view-applicants/{jobId}")
    public String viewApplicants(@PathVariable Long jobId, Model model) {
        Job job = jobService.getJobById(jobId).orElseThrow();
        List<Application> applications = applicationService.getApplicationsByJob(job);
        model.addAttribute("job", job);
        model.addAttribute("applications", applications);
        return "view-applicants";
    }

    @PostMapping("/application/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        applicationService.updateStatus(id, status);
        return "redirect:/employer/dashboard";
    }
}
