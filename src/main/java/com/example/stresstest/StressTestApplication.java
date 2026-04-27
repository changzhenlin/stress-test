package com.example.stresstest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class StressTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(StressTestApplication.class, args);
	}

}
