package com.api.account_opening;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class AccountOpeningApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountOpeningApplication.class, args);
	}

}
