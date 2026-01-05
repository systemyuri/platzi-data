/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.platzi.play.domain.repository;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import java.util.List;

/**
 *
 * @author systemyuri
 */
public interface MovieRepository {
    List<MovieDto> getAll();
    MovieDto find(long id);    
    MovieDto save(MovieDto record);
    MovieDto update(long id, UpdateMovieDto record);
    MovieDto delete(long id);
}
