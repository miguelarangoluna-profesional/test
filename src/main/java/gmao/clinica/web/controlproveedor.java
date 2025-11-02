package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.proveedor;
import gmao.clinica.service.proveedorservice;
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
public class controlproveedor {
    
    @Autowired
    private proveedorservice proveedorservice;
    
    @PostMapping("/guardarproveedor")
    public String guardarproveedor(@Valid proveedor p,Errors errores){
        if(errores.hasErrors()){
            return "proveedor/formularioproveedor";
        }
        proveedorservice.guardarproveedor(p);
        return "redirect:/listasprovee";
    }
    
    @GetMapping("/listasprovee")
    public String listaproveedor(proveedor p, Model modelo){
        var proveedores = proveedorservice.listaproveedor();
        modelo.addAttribute("proveedor", proveedores);
        return "proveedor/listaproveedor";
    }
    
    @GetMapping("/ventanaproveedores")
    public String ventanaproveedores(){
        return "redirect:/listasprovee";
    }
    
    @GetMapping("/agregarproveedor")
    public String agregarproveedor(proveedor p,Model modelo){
        return "proveedor/formularioproveedor";
    }
    
    @GetMapping("/editarproveedor/{codigo}")
    public String editproveedor(proveedor p,Model modelo){
        System.out.println("el codigo del proveedor es: "+p);
        p=proveedorservice.buscarproveedor(p);
        System.out.println("los datos de proveedor son: "+p);
        modelo.addAttribute("proveedor", p);
        return "proveedor/formularioproveedor";
    }
    
    @GetMapping("/eliminarproveedor")
    public String principal(proveedor p){
        System.out.println("el proveedor es: "+p);
        proveedorservice.eliminarproveedor(p);
        return "redirect:/listasprovee";
    }
}
