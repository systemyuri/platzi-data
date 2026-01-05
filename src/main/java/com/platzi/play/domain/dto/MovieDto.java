/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platzi.play.domain.dto;

import com.platzi.play.domain.enums.Genre;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;

/**
 *
 * @author systemyuri
 */
public record MovieDto(
        Long id,
        @NotBlank(message = "El titulo de la pelicula es obligatorio")
        String title,
        @Min(value = 20, message = "La duracion debe ser minino de 20 minutos")
        Integer duration,
        Genre genre,
        @PastOrPresent(message = "La fecha de lanzamiento debe ser anterior a la fecha actual")
        LocalDate releaseDate,
        @Min(value=0, message = "El rating no puede ser menor que 0")
        @Max(value=5, message = "El rating no puede ser mayor que 5")
        Double rating,        
        Boolean status
) {
    
}
