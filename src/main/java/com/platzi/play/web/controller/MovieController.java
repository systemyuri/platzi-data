/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platzi.play.web.controller;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.SuggestRequestDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.domain.service.MovieService;
import com.platzi.play.domain.service.PlatziPlayAiService;
import com.platzi.play.web.config.OpenApiDocs;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author systemyuri
 */
@RestController
@RequestMapping("/movies")
@Tag(
    name = OpenApiDocs.TAG_MOVIES,
    description = OpenApiDocs.MOVIES_DESCRIPTION
)
@Validated
public class MovieController {
    private final MovieService service;
    private final PlatziPlayAiService aiService;
    
    public MovieController(MovieService service, PlatziPlayAiService aiService) {
        this.service = service;
        this.aiService = aiService;
    }
    
    @Operation(
        summary = "Obtener todas las películas",
        description = "Recupera el listado completo de películas del catálogo Platzi."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Listado de películas obtenido exitosamente"
        ),
        @ApiResponse(
            responseCode = "500",
            description = OpenApiDocs.Messages.INTERNAL_SERVER_ERROR,
            content = @Content
        )
    })
    @GetMapping(
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<List<MovieDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
    
    @Operation(
        summary = "Obtener película por ID",
        description = "Recupera los detalles de una película específica utilizando su identificador único."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Película encontrada exitosamente",
            content = @Content(schema = @Schema(implementation = MovieDto.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = OpenApiDocs.Messages.MOVIE_NOT_FOUND,
            content = @Content
        ),
        @ApiResponse(
            responseCode = "400",
            description = "ID inválido",
            content = @Content
        )
    })
    @GetMapping(
        value = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<MovieDto> getById(
        @Parameter(
            description = "Identificador único de la película",
            example = OpenApiDocs.Examples.MOVIE_ID,
            required = true
        )
        @PathVariable long id
    ) {
         MovieDto item= service.find(id);
        if(item==null){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(item);
        }
    }
    
    @Operation(
        summary = "Crear nueva película",
        description = """
            Registra una nueva película en el catálogo de Platzi.
            
            ### Validaciones:
            - Título: Requerido, máximo 200 caracteres
            - Año: Entre 1888 y 2100
            - Género: Lista de géneros válidos
            """
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = OpenApiDocs.Messages.MOVIE_CREATED,
            content = @Content(schema = @Schema(implementation = MovieDto.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = OpenApiDocs.Messages.VALIDATION_ERROR,
            content = @Content
        ),
        @ApiResponse(
            responseCode = "417",
            description = "No se pudo crear la película",
            content = @Content
        )
    })
    @PostMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<MovieDto> save(
        @Parameter(
            description = "Datos de la película a crear",
            required = true
        )
        @RequestBody @Valid MovieDto record
    ) {
       MovieDto item= service.save(record);
        if(item==null){
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(item);
        }else{
            return ResponseEntity.status(HttpStatus.CREATED).body(item);
        }
    }
    
    @Operation(
        summary = "Actualizar película existente",
        description = "Modifica la información de una película existente en el catálogo."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = OpenApiDocs.Messages.MOVIE_UPDATED,
            content = @Content(schema = @Schema(implementation = MovieDto.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = OpenApiDocs.Messages.MOVIE_NOT_FOUND,
            content = @Content
        ),
        @ApiResponse(
            responseCode = "400",
            description = OpenApiDocs.Messages.VALIDATION_ERROR,
            content = @Content
        )
    })
    @PutMapping(
        value = "/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<MovieDto> update(
        @Parameter(
            description = "ID de la película a actualizar",
            example = OpenApiDocs.Examples.MOVIE_ID,
            required = true
        )
        @PathVariable long id,
        
        @Parameter(
            description = "Datos actualizados de la película",
            required = true
        )
        @RequestBody @Valid UpdateMovieDto record
    ) {
        return ResponseEntity.ok(service.update(id, record));
    }
    
    @Operation(
        summary = "Eliminar película",
        description = "Elimina una película del catálogo de forma permanente."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = OpenApiDocs.Messages.MOVIE_DELETED,
            content = @Content(schema = @Schema(implementation = MovieDto.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = OpenApiDocs.Messages.MOVIE_NOT_FOUND,
            content = @Content
        )
    })
    @DeleteMapping(
        value = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<MovieDto> delete(
        @Parameter(
            description = "ID de la película a eliminar",
            example = OpenApiDocs.Examples.MOVIE_ID,
            required = true
        )
        @PathVariable long id
    ) {
        MovieDto item= service.delete(id);
        if(item!=null){
            return ResponseEntity.ok(item);   
        }else{
            return ResponseEntity.notFound().build();
        }
    }
    
    @Operation(
        summary = "Generar sugerencias de películas",
        description = """
            Utiliza inteligencia artificial para generar recomendaciones personalizadas
            basadas en las preferencias del usuario.
            
            ### Proceso:
            1. Analiza las preferencias del usuario
            2. Busca coincidencias en la base de datos
            3. Genera descripciones personalizadas
            4. Retorna 5 recomendaciones
            
            ### Límites:
            - Máximo 500 caracteres en preferencias
            - 5 solicitudes por día por usuario
            """
    )
    @Tag(name = OpenApiDocs.TAG_AI)
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Sugerencias generadas exitosamente"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Preferencias inválidas o exceso de caracteres",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "429",
            description = "Límite de solicitudes excedido",
            content = @Content
        )
    })
    @PostMapping(
        value = "/suggest",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.TEXT_PLAIN_VALUE
    )
    public ResponseEntity<String> generateMoviesSuggestion(
        @Parameter(
            description = "Preferencias del usuario para personalizar sugerencias",
            example = OpenApiDocs.Examples.USER_PREFERENCES,
            required = true
        )
        @RequestBody @Valid SuggestRequestDto request
    ) {
        return ResponseEntity.ok(
            this.aiService.generateMoviesSuggestion(request.userPreferences())
        );
    }
}