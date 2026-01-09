package com.example.EmailGeneraterTemplate;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class EmailGeneraterTemplateApplication {

	public static void main(String[] args) {

		SpringApplication.run(EmailGeneraterTemplateApplication.class, args);
	}
	@Bean
	public RestTemplate restTemplate(){
		return new RestTemplate();
	}
	@Bean
	public Gson gson(){
		return  new GsonBuilder().setPrettyPrinting().create();
	}

}
