package com.example.clientePruebaTecnica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.clientePruebaTecnica")
@EntityScan(basePackages = "com.example.clientePruebaTecnica.Modelo")
@EnableJpaRepositories(basePackages = "com.example.clientePruebaTecnica.repositorio")
public class ClientePruebaTecnicaApplication {
	public static void main(String[] args) {
		SpringApplication.run(ClientePruebaTecnicaApplication.class, args);
	}
}
