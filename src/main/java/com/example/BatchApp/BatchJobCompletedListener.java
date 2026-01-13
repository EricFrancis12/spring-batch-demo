package com.example.BatchApp;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class BatchJobCompletedListener implements JobExecutionListener {

    @Override
    public void afterJob(JobExecution jobExecution) {
        if (jobExecution.getStatus() != BatchStatus.COMPLETED) {
            return;
        }

        String filePath = "src/main/resources/masked-data.csv";
        try {
            Files.lines(Paths.get(filePath)).forEach(System.out::println);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
