package com.example.demo.shell;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

@Slf4j
@ShellComponent
@RequiredArgsConstructor
public class BatchShellCommand {

    private final JobLauncher jobLauncher;
    private final Job job;

    @ShellMethod(key = "run-job", value = "Run job like scheduler")
    public String runScheduler() {

        new Thread(() -> {

            try {

                Thread.sleep(2000); // initial delay

                while (true) {

                    log.info("Job scheduler started to work");

                    jobLauncher.run(job,
                            new JobParametersBuilder()
                                    .addLong("uniqueness", System.nanoTime())
                                    .toJobParameters());

                    log.info("Job scheduler finished to work");

                    Thread.sleep(10000); // 10 sec delay
                }

            } catch (Exception e) {
                log.error("Error running job", e);
            }

        }).start();

        return "Scheduler started from shell";
    }
}