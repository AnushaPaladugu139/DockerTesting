package com.anu.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DockerTestProj01Application {

	public static void main(String[] args) {
		SpringApplication.run(DockerTestProj01Application.class, args);
		System.out.println("Welcome to Docker App");
	}

}
