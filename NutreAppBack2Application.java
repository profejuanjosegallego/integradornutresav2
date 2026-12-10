package com.example.NutreAppBack2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.sazon.nutricion.controllers.AlérgenoControlador;
import com.sazon.nutricion.repositories.IAlérgenoRepositorio;
import com.sazon.nutricion.services.AlérgenoServicio;
import com.sazon.nutricion.validations.AlérgenoValidacion;

@SpringBootApplication(scanBasePackageClasses = {
		NutreAppBack2Application.class, AlérgenoValidacion.class, AlérgenoServicio.class, AlérgenoControlador.class })
@EnableJpaRepositories(basePackageClasses = { NutreAppBack2Application.class, IAlérgenoRepositorio.class })
public class NutreAppBack2Application {

	public static void main(String[] args) {
		SpringApplication.run(NutreAppBack2Application.class, args);
	}

}
