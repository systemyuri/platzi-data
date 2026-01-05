/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platzi.play.domain.service;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.domain.repository.MovieRepository;
import dev.langchain4j.agent.tool.Tool;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author systemyuri
 */
@Service
public class MovieService {
    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }
    
    @Tool("Busca todas las peliculas que existan dentro de la plataforma")
    public List<MovieDto> getAll(){
        return this.repository.getAll();
    }
    
    public MovieDto find(long id){
        return this.repository.find(id);
    }
    
    public MovieDto save(MovieDto record){
        return this.repository.save(record);
    }
    
    public MovieDto update(long id, UpdateMovieDto record){
        return this.repository.update(id,record);
    }
    
    public MovieDto delete(long id){
        return this.repository.delete(id);
    }
    
    
    
    
}
