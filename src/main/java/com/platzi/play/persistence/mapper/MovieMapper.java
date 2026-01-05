/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.platzi.play.persistence.mapper;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.persistence.entity.MovieEntity;
import java.util.List;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

/**
 *
 * @author systemyuri
 */
@Mapper(componentModel = "spring", 
        unmappedTargetPolicy = ReportingPolicy.ERROR, // Reporta errores
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {GenreMapper.class,StatusMapper.class}
)
public interface MovieMapper {
    @Mapping(source="id", target="id")
    @Mapping(source="titulo", target="title")
    @Mapping(source="duracion", target="duration")
    @Mapping(source="genero", target="genre", qualifiedByName = "stringToGenre")
    @Mapping(source="fechaEstreno", target="releaseDate")
    @Mapping(source="clasificacion", target="rating")
    @Mapping(source="estado", target="status", qualifiedByName = "stringToStatus")
    MovieDto toDto(MovieEntity entity);            
    List<MovieDto> toDto(Iterable<MovieEntity> entities);
        
    @InheritInverseConfiguration
    @Mapping(source="genre", target="genero", qualifiedByName = "genreToString")
    @Mapping(source="status", target="estado", qualifiedByName = "statusToString")
    MovieEntity toEntity(MovieDto dto); 
    /*
    @Mapping(source="title", target="titulo")    
    @Mapping(source="releaseDate", target="fechaEstreno")    
    @Mapping(source="rating", target="clasificacion")    
    void updateEntityFromDto(UpdateMovieDto dto, @MappingTarget MovieEntity entity);
    */
}
