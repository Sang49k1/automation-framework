package com.sangnt5.automation.core.job;

import com.sangnt5.automation.core.executor.TaskExecutor;
import com.sangnt5.automation.tasks.BaseTask;
import org.quartz.Job;
import org.quartz.JobExecutionContext;

public class JobAdapter implements Job {

    @Override
    public void execute(JobExecutionContext context) {

        BaseTask task = (BaseTask) context.getMergedJobDataMap().get("task");

        TaskExecutor executor = new TaskExecutor();
        executor.execute(task);
    }
}