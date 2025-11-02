/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.registroelaboracion;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.registroelaboracionservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controladorregistroelaboracion {
    
    @Autowired
    private registroelaboracionservice regielabservice;
    
    @Autowired
    private equiposervice equiservice;
    
    @GetMapping("/ventanaregistroelaboracion")
    public String ventanaregistroelaboracion(Model modelo){
        return "redirect:/listaregistroelaboracion";
//          return "principal/index";
    }
    
    @GetMapping("/listaregistroelaboracion")
    public String listregistroelaboracion(registroelaboracion re,Model modelo){
        var listaregistroelaboracion = regielabservice.listaregistroelaboracion();
        modelo.addAttribute("registroelaboracion", listaregistroelaboracion);
        return "registroelaboracion/listaregistroelaboracion";
    }
    
    @PostMapping("/guardaregistroelaboracion")
    public String saveregistroelaboracion(@Valid registroelaboracion re,Errors errores,Model modelo,@RequestParam("seleccionequipo") String codequipo){
        if(errores.hasErrors()){
            return "registroelaboracion/formularioregistroelaboracion";
        }
        regielabservice.guardarregistroelaboracion(re);
        equipo e = new equipo();
        Integer codigo = Integer.parseInt(codequipo);
        e.setCodigo(codigo);
        e = equiservice.buscararequipo(e);
        System.out.println("el equipo es: "+e);
        re.setRegistroelaboracionequipo(e);
        regielabservice.guardarregistroelaboracion(re);
        return "redirect:/listaregistroelaboracion";
    }
    
    @GetMapping("/agregaregistroelaboracion")
    public String addregistroelaboracion(registroelaboracion re,Model modelo){
        var listequipo = equiservice.listarequipo();
        modelo.addAttribute("listaequipo", listequipo);
        return "registroelaboracion/formularioregistroelaboracion";
    }
    
    @GetMapping("/editaregistroelabora/{codigo}")
    public String editregistrarelaborar(registroelaboracion re, Model modelo){
        System.out.println("El codigo de registro es: "+re.getCodigo());
        log.info("**************"+re.getCodigo().toString());
        re = regielabservice.buscarregistroelaboracion(re);
        var listequipo = equiservice.listarequipo();
        modelo.addAttribute("listaequipo", listequipo);
        modelo.addAttribute("registroelaboracion", re);
         return "registroelaboracion/formularioregistroelaboracion";
    }
}
