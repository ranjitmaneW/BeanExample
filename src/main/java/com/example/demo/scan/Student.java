package com.example.demo.scan;

import org.springframework.stereotype.Component;

//when use @componant scan .bean is created automatically by Component Scanning 
public class Student {
	
	
	public void show() {
	
System.out.println("hi , manual bean creation");
}
}