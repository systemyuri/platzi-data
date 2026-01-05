package com.platzi.play;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.mapstruct.factory.Mappers;

@SpringBootApplication
//@MapperScan("com.platzi.play.persistence.mapper") 
public class PlatziDataApplication {

	public static void main(String[] args) {
		SpringApplication.run(PlatziDataApplication.class, args);
                
	}

}
