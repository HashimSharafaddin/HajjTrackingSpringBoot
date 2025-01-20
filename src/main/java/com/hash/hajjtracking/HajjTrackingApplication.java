package com.hash.hajjtracking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@SpringBootApplication(exclude={DataSourceAutoConfiguration.class})
//@EnableJpaRepositories(basePackages = "com.hash.hajjtracking.repository")
//@EntityScan(basePackages = "com.hash.hajjtracking.model")
//@ComponentScan(basePackages = {"com.hash.hajjtracking.service", "com.hash.hajjtracking.repository"})
public class HajjTrackingApplication {

	public static void main(String[] args) {
		SpringApplication.run(HajjTrackingApplication.class, args);
	}

}
