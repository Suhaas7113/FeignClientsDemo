package com.example.faculty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.faculty.feignClient")
public class FacultyApplication {
	public static void main(String[] args) {
		SpringApplication.run(FacultyApplication.class, args);
	}

}
