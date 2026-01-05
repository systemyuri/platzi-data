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
public class StatusMapper {
    
    @Named("stringToStatus")
    public static Boolean stringToStatus(String status){
        if(status==null){
            return false;
        }else{                        
            return "D".equalsIgnoreCase(status);                    
        }
    }
    
    @Named("statusToString")
    public static String statusToString(Boolean status){
        if(status==null){
            return "N";
        }else{            
            return status?"D":"N";
        }
    }
}
