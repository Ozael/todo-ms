package dev.ozael.task_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import dev.ozael.task_service.config.UserServiceProperties;

@SpringBootApplication
@EnableConfigurationProperties(UserServiceProperties.class)
public class TaskServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(TaskServiceApplication.class, args);
	}
}
