package com.sangnt5.automation.controller;

import com.sangnt5.automation.core.scheduler.SchedulerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final SchedulerService scheduler;

    public JobController(SchedulerService scheduler) {
        this.scheduler = scheduler;
    }

    @PostMapping("/start")
    public String start() throws Exception {
        scheduler.start();
        return "Scheduler started";
    }

    @PostMapping("/stop")
    public String stop() throws Exception {
        scheduler.stop();
        return "Scheduler stopped";
    }

    @GetMapping
    public String list() throws Exception {
        scheduler.listJobs();
        return "Listed jobs (check console)";
    }
}