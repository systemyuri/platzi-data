/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platzi.play.web.config;


import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.tags.Tag;

public class OpenApiDocs {
    
    // Constantes para tags (centralizadas para reutilización)
    public static final String TAG_MOVIES = "Películas";
    public static final String TAG_AI = "Inteligencia Artificial";
    
    // Descripciones reutilizables
    public static final String MOVIES_DESCRIPTION = """
        ## 🎬 Gestión de Catálogo de Películas
        
        Endpoints para administrar el inventario de películas sugeridas por la comunidad Platzi.
        
        ### Permisos requeridos:
        - `movies:read` para consultas (GET)
        - `movies:write` para creación y modificación (POST, PUT)
        - `movies:delete` para eliminaciones (DELETE)
        
        ### Rate limiting:
        - 100 requests/min por usuario autenticado
        - 10 requests/min para usuarios anónimos
        
        [Ver guía completa](https://platzi.com/docs/movies-api)
        """;
    
    public static final String AI_DESCRIPTION = """
        ## 🤖 Sugerencias con IA
        
        Endpoints que utilizan inteligencia artificial para generar recomendaciones
        personalizadas de películas basadas en preferencias de usuarios.
        
        ### Tecnología:
        - **Motor:** GPT-4 (OpenAI)
        - **Entrenamiento:** Dataset de películas Platzi
        - **Límite:** 5 sugerencias por día por usuario
        
        [Ver documentación técnica](https://platzi.com/docs/ai-integration)
        """;
    
    /*
    // External docs reutilizables
    public static final ExternalDocumentation MOVIES_EXTERNAL_DOCS = @ExternalDocumentation(
        description = "Wiki del dominio de Películas",
        url = "https://github.com/platzi/movies-api/wiki"
    );
    
    public static final ExternalDocumentation AI_EXTERNAL_DOCS = @ExternalDocumentation(
        description = "Documentación de la API de IA",
        url = "https://platform.openai.com/docs/api-reference"
    );
    */
    // Messages y descripciones comunes
    public static class Messages {
        public static final String MOVIE_NOT_FOUND = "Película no encontrada con el ID proporcionado";
        public static final String MOVIE_CREATED = "Película creada exitosamente";
        public static final String MOVIE_UPDATED = "Película actualizada exitosamente";
        public static final String MOVIE_DELETED = "Película eliminada exitosamente";
        public static final String VALIDATION_ERROR = "Error de validación en los datos de entrada";
        public static final String INTERNAL_SERVER_ERROR = "Error interno del servidor";
    }
    
    // Examples para parámetros
    public static class Examples {
        public static final String MOVIE_ID = "123";
        public static final String MOVIE_TITLE = "El Padrino";
        public static final String MOVIE_YEAR = "1972";
        public static final String USER_PREFERENCES = "Películas de ciencia ficción con finales sorprendentes";
    }
}