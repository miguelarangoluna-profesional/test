/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author miguelarcadioarangoluna
 */
@RestController
public class controladorest {
    
    
    @RequestMapping(value = "producto",method = RequestMethod.GET)
    public String practica(){
        return "Hola esta es una prueba";
    }
    
}
