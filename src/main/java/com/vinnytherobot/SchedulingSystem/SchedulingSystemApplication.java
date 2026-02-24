package com.vinnytherobot.SchedulingSystem;

import com.vinnytherobot.SchedulingSystem.config.EnvLoader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SchedulingSystemApplication {

	static {
		new EnvLoader();
	}

	public static void main(String[] args) {
		SpringApplication.run(SchedulingSystemApplication.class, args);
	}

}
