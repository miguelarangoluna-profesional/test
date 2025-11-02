/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controldadorequipodatotecnico {
    
    
    @Autowired
    private equiposervice equiposervice;
    
    private equipo equipo;
    
    @GetMapping("/listarequipodatotecnico")
    public String listaequipodatotecnico(equipo e,Model modelo){
        var listaequipo = equiposervice.listarequipo();
////        var listaequipodatotecnico = eds.listarequipodatostecnicos();
//        modelo.addAttribute("relacionequipodatotecnico", listaequipodatotecnico);
        modelo.addAttribute("listaequipo", listaequipo);
        return "relacionequipodatotecnico/listaequipodatotecnico";
    }
    
    @GetMapping("/ventanaequipodatotecnico")
    public String registrarequipodatotecnico(){
        return "redirect:/listarequipodatotecnico";
    }
    
    @GetMapping("/agregarequipodato")
    public String formularioequipodatotecnico(equipo e,Model modelo){
        var listaequipo = equiposervice.listarequipo();
        modelo.addAttribute("listaequipo", listaequipo);
        return "relacionequipodatotecnico/formularioequipodatotecnico";
    }
    
    @PostMapping("/guardarequipodatotecnico")
    public String guardarequipodato(equipo e, String seleccionequipo){
        System.out.println("La seleccion es: "+seleccionequipo);
        Integer codigoequipo = Integer.parseInt(seleccionequipo);
        System.out.println("codigo equipo "+codigoequipo);
        equipo = new equipo();
        equipo.setCodigo(codigoequipo);
//        e.guardarequipodatostecnicos(e);////
        System.out.println("equipo a buscar: \n"+equipo);
        equiposervice.buscararequipo(equipo);
        equipo=equiposervice.buscararequipo(equipo);
        System.out.println("equipo: "+equipo);
//        e.setEquipos(equipo);
//        e.guardarequipodatostecnicos(e);
//        eds.buscarequipodatotecnico(edt);
//        System.out.println("equipo service es: "+eds.buscarequipodatotecnico(edt));
        System.out.println("los datos completos son: \n"+e);
        return "principal/index";
    }
}
