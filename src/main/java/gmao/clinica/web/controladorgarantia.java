/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.garantia;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.garantiaservice;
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
public class controladorgarantia {
    
    @Autowired
    private garantiaservice garantiaservice;
    
    
    @Autowired
    private equiposervice equiposervice;
    
    @GetMapping("/listagarantia")
    public String listagarantia(Model modelo){
        var gar= garantiaservice.listagarantia();
        modelo.addAttribute("garantia",gar);
        return "garantia/listagarantia";
    }
    
    @GetMapping("/editargarantia/{codigo}")
    public String editgarantia(@Valid garantia ga,Errors errores,Model modelo){
        return "redirect:/listagarantia";
    }
    
    @GetMapping("/eliminargarantia")
    public String deletegarantia(Model modelo){
        return "garantia/listagarantia";
    }
    
    
    @GetMapping("/ventanagarantia")
    public String ventanagaratia(){
        return "redirect:/listagarantia";
    }
    
    @GetMapping("/agregargarantia")
    public String registrargarantia(garantia ga, Model modelo){
        var listaequipo = equiposervice.listarequipo();
        modelo.addAttribute("selecequipo", listaequipo);
        return "garantia/formulariogarantia";
    }
    
    @PostMapping("/guardargarantia")
    public String savegarantia(@Valid garantia ga,Errors errores, Model modelo,@RequestParam("seleccionequipo") String codigo){
        if(errores.hasErrors()){
            return "garantia/formulariogarantia";
        }
        System.out.println("el parametro es: "+codigo);
        Integer cod = Integer.parseInt(codigo);
        garantiaservice.guardargarantia(ga);
        System.out.println("garantia: "+ga);
        equipo e = new equipo();
        e.setCodigo(cod);
        e= equiposervice.buscararequipo(e);
        ga.setGarantiaequipo(e);
        System.out.println("equipo: "+e);
        System.out.println("garantia: "+ga);
        ga.setGarantiaequipo(e);
        garantiaservice.guardargarantia(ga);
        System.out.println("los datos: "+ga);
        return "redirect:/listagarantia";
    }
}
