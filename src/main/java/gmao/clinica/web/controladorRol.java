/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.Rol;
import gmao.clinica.service.rolservice;
import jakarta.validation.Valid;
import lombok.Data;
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
@Data
public class controladorRol {
    
    @Autowired
    private rolservice rolservi;
    
    @GetMapping("/listarol")
    public String listaderoles(Rol rol,Model modelo){
        var listroles = rolservi.listarol();
        modelo.addAttribute("listaroles", listroles);
        return "Roles/listarol";
    }
    
    @GetMapping("/agregarol")
    public String agregarol (Rol rol){
        return "Roles/formularioroles";
    }
    
    @GetMapping("/ventanaroles")
    public String ventanarol(){
        return "redirect:/listarol";
    }
    
    @PostMapping("/guardarol")
    public String guardaroles(@Valid Rol rol,Errors errores,Model modelo){
        if(errores.hasErrors()){
            return "Roles/formularioroles";
        }
        rolservi.guardarol(rol);
        return "redirect:/listarol";
    }
}
