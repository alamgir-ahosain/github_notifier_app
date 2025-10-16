package com.alamgir.github_notifier_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling

public class GithubNotifierAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(GithubNotifierAppApplication.class, args);
	}

}
