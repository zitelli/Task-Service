package com.example.taskservice.config;

import com.example.taskservice.controller.TestTaskController;
import com.example.taskservice.repository.TaskRepository;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@TestConfiguration
@Profile("test")
public class TestControllerConfig {

    @Bean
    public TestTaskController taskController(TaskRepository taskRepo) {
        return new TestTaskController(taskRepo);   // constructor injection
    }
}
