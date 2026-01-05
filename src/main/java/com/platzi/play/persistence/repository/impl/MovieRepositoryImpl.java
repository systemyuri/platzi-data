/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platzi.play.persistence.repository.impl;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.domain.exception.MovieAlreadyExistsException;
import com.platzi.play.domain.repository.MovieRepository;
import com.platzi.play.persistence.crud.MovieCrud;
import com.platzi.play.persistence.entity.MovieEntity;
import com.platzi.play.persistence.mapper.MovieMapper;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author systemyuri
 */
@Repository
public class MovieRepositoryImpl implements MovieRepository{        
    private final MovieCrud crud;
    private final MovieMapper mapper;
    
    public MovieRepositoryImpl(MovieCrud crud, MovieMapper mapper) {
        this.crud = crud;
        this.mapper=mapper;
    }

    @Override
    public List<MovieDto> getAll() {
        return this.mapper.toDto(this.crud.findAll());
    }

    @Override
    public MovieDto find(long id) {
        return this.mapper.toDto(this.crud.findById(id).orElse(null));
        
    }

    @Override
    public MovieDto save(MovieDto record) {
        if(this.crud.findFirstByTitulo(record.title())!=null){
            throw new MovieAlreadyExistsException(record.title());
        }
        MovieEntity entity = this.mapper.toEntity(record);
        entity.setEstado("D");
        return mapper.toDto(this.crud.save(entity));
    }

    @Override
    public MovieDto update(long id, UpdateMovieDto record) {
        MovieEntity entity = crud.findById(id).orElse(null);
        if(entity!=null){
            entity.setTitulo(record.title());
            entity.setClasificacion(BigDecimal.valueOf(record.rating()));
            entity.setFechaEstreno(record.releaseDate());
            
            return mapper.toDto(this.crud.save(entity));
        }else{
            return null;
        }
    }
    
    @Override
    public MovieDto delete(long id) {
        MovieEntity entity = crud.findById(id).orElse(null);
        if(entity!=null){
            this.crud.delete(entity);            
            return mapper.toDto(entity);
        }else{
            return null;
        }
    }
    
}
