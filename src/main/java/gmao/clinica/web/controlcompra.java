/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.compra;
import gmao.clinica.service.compraservice;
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
public class controlcompra {
    
    @Autowired
    private compraservice compraservice;
    
    @GetMapping("/listacompra")
    public String listadecompra(compra c,Model modelo){
        var listacompra = compraservice.listarcompra();
        modelo.addAttribute("compra",listacompra);
        return "compra/listacompra";
    }
    
    
    @PostMapping("/guardarcompra")
    public String guardarcompra(@Valid compra c, Errors errores,Model modelo){
        if(errores.hasErrors()){
            return "compra/formulariocompra";
        }
        compraservice.guardarcompra(c);
        return "redirect:/listacompra";
    }
    
    @GetMapping("/ventanacompra")
    public String controlcompra(){
        return "redirect:/listacompra";
    }
    
    @GetMapping("/agregarcompra")
    public String addcompra(compra c){
        return "compra/formulariocompra";
    }
}
