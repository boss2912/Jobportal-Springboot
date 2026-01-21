package com.app.jobportal;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.app.jobportal.model.Job;

import jakarta.annotation.PostConstruct;

@RestController
public class JobController {

    private List<Job> jobsList;

    @PostConstruct
    public void init() {
        jobsList = new ArrayList<>();

        jobsList.add(new Job(
                "1",
                "Software Engineer",
                "Develop software applications",
                LocalDate.now()
        ));

        jobsList.add(new Job(
                "2",
                "Data Scientist",
                "Analyze data and develop models",
                LocalDate.now()
        ));
    }

    // ✅ URL ที่ 1
    @GetMapping("/jobs")
    public List<Job> getJobs() {
        for (Job job : jobsList) {
            job.setLastAccessDate(LocalDateTime.now());
            job.addNumViews();
        }
        return jobsList;
    }

    // ✅ URL ที่ 2 และ 3
    @GetMapping("/jobs/search/{keyword}")
    public List<Job> searchJobs(@PathVariable String keyword) {
        List<Job> result = new ArrayList<>();

        for (Job job : jobsList) {
            if (job.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                job.getDescription().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(job);
            }
        }
        return result;
    }
}
