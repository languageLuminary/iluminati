package com.tek;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
public class BookMyDoctorApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookMyDoctorApplication.class, args);
	}

}
