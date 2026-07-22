package com.o4tapabrato.institutemanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class InstitutemanagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(InstitutemanagerApplication.class, args);
	}
}