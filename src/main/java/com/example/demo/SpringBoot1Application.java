package com.example.demo;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

// This application is without spring-boot-starter-web dependency, So it is no Web application, it is stand-alone Application

@SpringBootApplication
public class SpringBoot1Application {

	public static void main(String[] args) {
		
		// This is old way, because more hard coding
		ApplicationContext context=SpringApplication.run(SpringBoot1Application.class, args);
		MyClass bean1=context.getBean(MyClass.class);
		
		bean1.printMessage("Bhausaheb");
		
		
		
		System.out.println("Hello Bhau");
	}

}
