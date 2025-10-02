package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class MyClass {

	public void printMessage(String name) {
		System.out.println("Hello "+ name);
	}
	
}
