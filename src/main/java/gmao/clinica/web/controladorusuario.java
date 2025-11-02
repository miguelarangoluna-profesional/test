/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.Usuario;
import gmao.clinica.service.usuarioservice;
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
public class controladorusuario {
    
    @Autowired
    private usuarioservice useservice;
    
    @GetMapping("/agregarusuario")
    public String addusuario(Usuario use){
        return "Usuario/formulariousuario";
    }
    
    @PostMapping("/guardarusuario")
    public String guardausuario(@Valid Usuario us,Errors errores,Model modelo){
        if(errores.hasErrors()){
            return "Usuario/formulariousuario";
        }
        useservice.guardarusuario(us);
        return "redirect:/listarusuario";
    }
    
    @GetMapping("/listarusuario")
    public String listausuario(Usuario use, Model modelo){
        var lista = useservice.listausuario();
        modelo.addAttribute("user", lista);
        return "Usuario/listausuario";
    }
    
    @GetMapping("/ventanausuario")
    public String ventanausuario(){
        return "redirect:/listarusuario";
    }
}
