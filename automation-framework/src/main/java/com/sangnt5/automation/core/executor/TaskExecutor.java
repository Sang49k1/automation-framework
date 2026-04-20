package com.sangnt5.automation.core.executor;

import com.sangnt5.automation.tasks.BaseTask;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TaskExecutor {

    private static final Logger logger = LoggerFactory.getLogger(TaskExecutor.class);

    private final int MAX_RETRY = 3;

    public void execute(BaseTask task) {

        int attempt = 0;

        while (attempt < MAX_RETRY) {
            try {
                logger.info("Running task: {} (attempt {})",
                        task.getClass().getSimpleName(),
                        attempt + 1);

                task.run();

                logger.info("Task SUCCESS");
                return;

            } catch (Exception e) {
                attempt++;

                logger.error("Task FAILED: {}", e.getMessage());

                if (attempt >= MAX_RETRY) {
                    logger.error("Task FAILED after max retries");
                }

                try {
                    Thread.sleep(1000 * attempt);
                } catch (InterruptedException ignored) {}
            }
        }
    }
}