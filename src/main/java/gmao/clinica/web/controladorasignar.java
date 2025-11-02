/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.asignacion;
import gmao.clinica.domain.periodicidad;
import gmao.clinica.domain.servicio;
import gmao.clinica.domain.ubicacion;
import gmao.clinica.service.asignacionservice;
import gmao.clinica.service.periodicidadservice;
import gmao.clinica.service.servicioservice;
import gmao.clinica.service.ubicacionservice;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controladorasignar {
    
    @Autowired
    private asignacionservice aservice;
    
    @Autowired
    private servicioservice sservice;
    
    @Autowired
    private ubicacionservice uservice;
    
    @Autowired
    private periodicidadservice pservice;
    
    @GetMapping("/asignar")
    public String ventanaAsignar(){
        return "redirect:/listasignar";
    }
    
    @GetMapping("/agregarasignar")
    public String agregarasignar(asignacion a, servicio s,ubicacion u,periodicidad p,Model modelo){
        var listaservicio = sservice.listarservicio();
        var listaubicacion = uservice.listaubicacion();
        var listaperiodicidad = pservice.listaperiodicidad();
        modelo.addAttribute("listaservicio", listaservicio);
        modelo.addAttribute("listaubicacion", listaubicacion);
        modelo.addAttribute("listaperiodicidad", listaperiodicidad);
        return "asignar/formularioasignar";
    }
    
    @GetMapping("/listasignar")
    public String listaasignar(asignacion a,Model modelo){
        var listasignar = aservice.listaasignacion();
        
        modelo.addAttribute("asignacion", listasignar);
        return "asignar/listaasignar";
    }
    
    @GetMapping("/editarasignar")
    public String editaasignar(){
        return "redirect:/";
    }
    
    @GetMapping("/eliminarasignar")
    public String deleaasignar(){
        return "redirect:/";
    }
    
    
    @PostMapping("/guardarasignar")
    public String saveguardarasignar(asignacion a,
            Model modelo,
            @RequestParam("selec_servicio")String ser,
            @RequestParam("selec_ubicacion")String ubi,
            @RequestParam("selec_periodicidad")String per){
        servicio s = new servicio();
        ubicacion u = new ubicacion();
        periodicidad p = new periodicidad();
        s.setCodigo(Integer.valueOf(ser));
        u.setCodigo(Integer.valueOf(ubi));
        p.setCodigo(Integer.valueOf(per));
        
        a.setService(s);
        a.setUbicaciones(u);
        a.setFrecuencia(p);
        aservice.guardarasignacion(a);
        System.out.println("los datos provenientes son:\n "+ser+" "+ubi+" "+per);
        return "redirect:/listasignar";
    }
    
    @GetMapping("/asignarservicio")
    public String reenviar(){
        return "redirect:/";
    }
}
