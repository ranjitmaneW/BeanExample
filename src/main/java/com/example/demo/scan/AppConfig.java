package com.example.demo.scan;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean//manual bean creation  use for thrid party libary and classes
	public Student student() {
		
		return new Student();
	}

}
 