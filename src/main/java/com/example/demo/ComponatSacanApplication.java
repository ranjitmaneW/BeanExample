package com.example.demo;

import java.applet.AppletContext;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.example.demo.scan.Student;

@SpringBootApplication
public class ComponatSacanApplication {

	public static void main(String[] args) {
	ApplicationContext context	=SpringApplication.run(ComponatSacanApplication.class, args);
	Student bean = context.getBean(Student.class);
	
	bean.show();
	
	}

}
/*@EnableAutoConfiguration
@SpringBootConfiguration
@ComponentScan*/