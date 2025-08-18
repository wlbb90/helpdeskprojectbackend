package com.wagner.helpdesk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HelpdeskApplication{


	
	public static void main(String[] args) {
		SpringApplication.run(HelpdeskApplication.class, args);
	}


	@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> {
			System.out.println("*****************************************************");
			System.out.println("* *");
			System.out.println("* APLICAÇÃO HELPDESK INICIADA COM SUCESSO!      *");
			System.out.println("* *");
			System.out.println("*****************************************************");
		};
	}
}