package com.sangnt5.automation.core.scheduler;

import com.sangnt5.automation.core.job.JobAdapter;
import com.sangnt5.automation.tasks.BaseTask;
import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;
import org.quartz.impl.matchers.GroupMatcher;
import org.springframework.stereotype.Service;

@Service
public class SchedulerService {

    private Scheduler scheduler;

    public void start() throws Exception {
        scheduler = StdSchedulerFactory.getDefaultScheduler();
        scheduler.start();
    }

    public void stop() throws Exception {
        if (scheduler != null) {
            scheduler.shutdown();
        }
    }

    public void schedule(BaseTask task, int intervalSeconds) throws Exception {

        JobDataMap data = new JobDataMap();
        data.put("task", task);

        JobDetail job = JobBuilder.newJob(JobAdapter.class)
                .usingJobData(data)
                .withIdentity(task.getClass().getSimpleName())
                .build();

        Trigger trigger = TriggerBuilder.newTrigger()
                .withSchedule(SimpleScheduleBuilder
                        .simpleSchedule()
                        .withIntervalInSeconds(intervalSeconds)
                        .repeatForever())
                .build();

        scheduler.scheduleJob(job, trigger);
    }

    // 🔥 NEW: list jobs
    public void listJobs() throws Exception {
        for (String groupName : scheduler.getJobGroupNames()) {
            for (JobKey jobKey : scheduler.getJobKeys(GroupMatcher.jobGroupEquals(groupName))) {
                System.out.println("Job: " + jobKey.getName());
            }
        }
    }
}