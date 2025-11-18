package com.project2.filterpdfs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.project2")
public class FilterpdfsApplication {

	public static void main(String[] args) {
		SpringApplication.run(FilterpdfsApplication.class, args);
	}

}
