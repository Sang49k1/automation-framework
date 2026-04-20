package com.sangnt5.automation;

import com.sangnt5.automation.core.scheduler.SchedulerService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        SchedulerService scheduler = new SchedulerService();
        scheduler.start();

        // load config + schedule như cũ...

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter command (list / stop): ");
            String cmd = scanner.nextLine();

            if ("list".equalsIgnoreCase(cmd)) {
                scheduler.listJobs();
            } else if ("stop".equalsIgnoreCase(cmd)) {
                scheduler.stop();
                break;
            }
        }
    }
}