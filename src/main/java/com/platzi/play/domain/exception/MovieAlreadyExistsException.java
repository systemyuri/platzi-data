/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platzi.play.domain.exception;

/**
 *
 * @author systemyuri
 */
public class MovieAlreadyExistsException extends RuntimeException{
    public MovieAlreadyExistsException(String titulo){
        super("La pelicula "+titulo+" ya existe.");
    }
    
}
