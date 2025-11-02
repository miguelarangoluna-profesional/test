/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.equipo_proveedor;
import gmao.clinica.domain.proveedor;
import gmao.clinica.service.equipoproveedorservice;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.proveedorservice;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import lombok.Data;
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
@Data
public class controladorequipoproveedor {
    
    @Autowired
    private equiposervice equipservice;
    
    @Autowired
    private proveedorservice proservice;
    
    @Autowired
    private equipoproveedorservice equipopreveedorservi;
    
    @GetMapping("/ventanaequipoproveedor")
    public String ventanaequipoproveedor(){
        return "redirect:/listaequipoproveedor";
    }
    
    @GetMapping("/listaequipoproveedor")
    public String listaequipoproveedor(equipo_proveedor ep, Model modelo){
        var listaequipoproveedor = equipopreveedorservi.Listarequipoproveedor();
        modelo.addAttribute("equipoproveedor", listaequipoproveedor);
        return "relacionequipoproveedor/listaequipoproveedor";
    }
    
    @GetMapping("/agregarequipoproveedor")
    public String formularioequipoproveedor(equipo_proveedor ep,Model modelo){
        equipo_proveedor rep = new equipo_proveedor();
        var listaequipo = equipservice.listarequipo();
        var listaproveedor = proservice.listaproveedor();
        modelo.addAttribute("selecequipo", listaequipo);
        modelo.addAttribute("selecproveedor", listaproveedor);
        return "relacionequipoproveedor/formularioequipoproveedor";
    }
    
    /*
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        String n = request.getParameter("nombre");
        
    }
    */
    
    @PostMapping("/guardarequipoproveedor")
    public String guardarequipoproveedor(@Valid equipo_proveedor ep,Errors errores,Model modelo,@RequestParam("seleccionequipo") String codigoequipo,@RequestParam("seleccionproveedor") String codigoproveedor){
        if(errores.hasErrors()){
            return "relacionequipoproveedor/formularioequipoproveedor";
        }
        System.out.println("El equipo proveedor: "+ep);
        equipopreveedorservi.guardarequipoproveedor(ep);
        System.out.println("Se guardará la siguiente informacion: "+ep);
        Integer codequipo = Integer.parseInt(codigoequipo);
        Integer codproveedor = Integer.parseInt(codigoproveedor);
        equipo e = new equipo();
        proveedor pr = new proveedor();
        e.setCodigo(codequipo);
        pr.setCodigo(codproveedor);
        e = equipservice.buscararequipo(e);
        pr = proservice.buscarproveedor(pr);
        ep.setEquipo(e);
        ep.setProveedor(pr);
        equipopreveedorservi.guardarequipoproveedor(ep);
        System.out.println("El equipo: "+e);
        System.out.println("El proveedor: "+pr);
        return "redirect:/listaequipoproveedor";
    }
}
