package com.sangnt5.automation.tasks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SampleTask implements BaseTask {

    private static final Logger logger = LoggerFactory.getLogger(SampleTask.class);

    @Override
    public void run() {
        logger.info("Task chạy OK nè");
    }
}