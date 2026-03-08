package com.Vedant.MicroservicesQuizApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.modelmapper.ModelMapper;   // ✅ IMPORTANT IMPORT

@SpringBootApplication
public class MicroservicesQuizAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicesQuizAppApplication.class, args);
	}

	@Configuration
	public class AppConfig {

		@Bean
		public ModelMapper modelMapper() {
			return new ModelMapper();
		}
	}
}