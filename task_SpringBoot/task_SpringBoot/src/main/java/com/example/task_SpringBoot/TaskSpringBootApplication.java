package com.example.task_SpringBoot;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

@SpringBootApplication
public class TaskSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskSpringBootApplication.class, args);
	}
	@Bean
	public Jackson2ObjectMapperBuilder jackson2ObjectMapperBuilder() {
		return new Jackson2ObjectMapperBuilder()
				.indentOutput(true)
				.serializationInclusion(JsonInclude.Include.NON_NULL);
	}
}
