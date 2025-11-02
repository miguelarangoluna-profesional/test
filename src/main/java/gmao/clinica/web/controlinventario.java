package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.inventario;
import gmao.clinica.service.*;
import jakarta.validation.Valid;
import java.util.ArrayList;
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
public class controlinventario {
    
    @Autowired
    private inventarioservice invservice;
    
    @Autowired    
    private equiposervice equiservice;
    
    @GetMapping("/listainventario")
    public String listarinventario(inventario in,Model modelo){
        var listainventario = invservice.listarinventario();
        modelo.addAttribute("inventario",listainventario);
        return "inventario/listainventario";
    }
    
    @PostMapping("/guardarinventario")
    public String addinventario(@Valid inventario in,Errors errores, Model modelo,@RequestParam("descripcionequipo") String nombreequipo){
        if(errores.hasErrors()){
            return "inventario/formularioinventario";
        }
        
        invservice.guardarinventario(in);
        System.out.println("El codigo es: "+nombreequipo);
        equipo e = new equipo();
        e.setCodigo(Integer.parseInt(nombreequipo));
        e = equiservice.buscararequipo(e);
        in.setEquipoinventario(e);
        invservice.guardarinventario(in);
        return "redirect:/listainventario";
    }
    
    @GetMapping("/ventanainventario")
    public String inicioinventario(){
        return "redirect:/listainventario";
    }
    
    @GetMapping("/agregarinventario")
    public String agregarinventario(Model modelo,inventario inv){
        var listaequipo = equiservice.listarequipo();
        System.out.println("lista equipo "+listaequipo);
        modelo.addAttribute("lis", listaequipo);
        return "inventario/formularioinventario";
    }
    
    @GetMapping("/listapruebainventario")
    public String listaprueba(Model modelo,String lista1){
        ArrayList<String> lista = new ArrayList<>();
        lista.add("seleccion 1");
        lista.add("seleccion 2");
        lista.add("seleccion 3");
        System.out.println("lista "+lista);
        modelo.addAttribute("lis", lista);
        return "inventario/listainven";
    }
}
