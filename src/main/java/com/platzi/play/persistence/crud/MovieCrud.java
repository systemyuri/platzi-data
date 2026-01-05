/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platzi.play.persistence.crud;

import com.platzi.play.persistence.entity.MovieEntity;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author systemyuri
 */
public interface MovieCrud extends CrudRepository<MovieEntity,Long>{
    MovieEntity findFirstByTitulo(String titulo);
}
