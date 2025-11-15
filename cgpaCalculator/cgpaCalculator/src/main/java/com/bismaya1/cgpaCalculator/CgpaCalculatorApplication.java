package com.bismaya1.cgpaCalculator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.bismaya1.cgpaCalculator")
public class CgpaCalculatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(CgpaCalculatorApplication.class, args);
	}

}
