/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.platzi.play.persistence.mapper;

import com.platzi.play.domain.enums.Genre;
import org.mapstruct.Named;

/**
 *
 * @author systemyuri
 */
public class GenreMapper {
    
    @Named("stringToGenre")
    public static Genre stringToGenre(String genero){
        if(genero==null){
            return null;
        }else{            
            return switch(genero.toUpperCase()){
                        case "ACCION" -> Genre.ACTION;
                        case "COMEDIA" -> Genre.COMEDY;
                        case "DRAMA" -> Genre.DRAMA;
                        case "ANIMADA" -> Genre.ANIMATED;
                        case "TERROR" -> Genre.HORROR;
                        case "CIENCIA_FICCION" -> Genre.SCI_FI;
                            
                        default -> null;    
                    };            
        }
    }
    
    @Named("genreToString")
    public static String genreToString(Genre genre){
        if(genre==null){
            return null;
        }else{            
            return switch(genre){
                        case Genre.ACTION -> "ACCION";
                        case Genre.COMEDY -> "COMEDIA";
                        case Genre.DRAMA -> "DRAMA";
                        case Genre.ANIMATED -> "ANIMADA";
                        case Genre.HORROR -> "TERROR";
                        case Genre.SCI_FI -> "CIENCIA_FICCION";
                            
                        default -> null;    
                    };            
        }
    }
}
