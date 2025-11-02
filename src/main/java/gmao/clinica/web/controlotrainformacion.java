/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.otra_informacion;
import gmao.clinica.service.otrainformacionservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controlotrainformacion {
    
    @Autowired
    private otrainformacionservice otherservice;
    
    @GetMapping("/listaotherinformation")
    public String listarotrainformacion(otra_informacion oi,Model modelo){
        var listaotrainfo = otherservice.listarotrainformacion();
        modelo.addAttribute("otrainfo", listaotrainfo);
        return "otrainformacion/listaotrainformacion";
    }
    
    @PostMapping("/guardarotherinformation")
    public String guardarotrainformation(@Valid otra_informacion oi,Errors errores){
        if(errores.hasErrors()){
            return "otrainformacion/listaotrainformacion";
        }
        otherservice.guardarotrainformacion(oi);
        return "redirect:/listaotherinformation";
    }
    
    @GetMapping("/ventanaotrainformacion")
    public String registrarotrainfo(otra_informacion oi){
        return "otrainformacion/listaotrainformacion";
    }
    
    @GetMapping("/registrarotroinfo")
    public String registraservicio(otra_informacion oi){
        return "otrainformacion/formulariootrainformacion";
    }
}
