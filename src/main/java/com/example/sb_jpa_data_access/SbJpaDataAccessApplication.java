package com.example.sb_jpa_data_access;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SbJpaDataAccessApplication {

	private static final Logger logger = LoggerFactory.getLogger(SbJpaDataAccessApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(SbJpaDataAccessApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(CustomerRepository repo) {
		return (args) -> {
			// save a few customers
			repo.save(new Customer("Jack", "Bauer"));
			repo.save(new Customer("Chloe", "O'Brien"));
			repo.save(new Customer("Kim", "Bauer"));
			repo.save(new Customer("Kimothy", "Blake"));
			repo.save(new Customer("Arnold", "Palmer"));

			// fetch a few customers
			logger.info("Customers found with findAll():");
			logger.info("-------------------------------");
			repo.findAll().forEach(customer -> {
				logger.info(customer.toString());
			});
			logger.info("");

			// fetch an individual customer by ID
			repo.findById(1L).ifPresent(customer -> {
				logger.info("Customer found with findById(1L):");
				logger.info("---------------------------------");
				logger.info(customer.toString());
				logger.info("");
			});

			// fetch customers by last name
			logger.info("Customer found with findByLastName('Bauer'):");
			logger.info("--------------------------------------------");
			repo.findByLastName("Bauer").forEach(bauer -> {
				logger.info(bauer.toString());
			});
			logger.info("");
			
		};
	}

}
