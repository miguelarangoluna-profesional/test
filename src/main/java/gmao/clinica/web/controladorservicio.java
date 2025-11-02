package gmao.clinica.web;

import gmao.clinica.domain.servicio;
import gmao.clinica.service.servicioservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
 


@Controller
@Slf4j
public class controladorservicio {
    
    @Autowired
    private servicioservice servicioservicio;
    
    @GetMapping("/ventanaservicio")
    public String service(){
        return "redirect:/listarservicio";
    }
    
    @GetMapping("/listarservicio")
    public String listaservicio(servicio s, Model modelo){
        var listaser= servicioservicio.listarservicio();
        modelo.addAttribute("servicio", listaser);
        return "servicio/listaservicio";
    }
    
    @GetMapping("/agregarservicio")
    public String addservice(servicio s,Model modelo){
        
        return "servicio/formularioservicio";
    }
    
    @PostMapping("/guardarservicio")
    public String saveservicio (@Valid servicio s,Errors errores,Model modelo){
        if(errores.hasErrors()){
            return "servicio/formularioservicio";
        }
        servicioservicio.guardarservicio(s);
        return "redirect:/listarservicio";
    }
    
    @GetMapping("/editarservicio/{codigo}")
    public String editservicio(servicio s, Model modelo){
        s = servicioservicio.buscarservicio(s);
        modelo.addAttribute("servicio",s);
        return "servicio/formularioservicio";
    }
    
    @GetMapping("/eliminarservicio")
    public String deleteservice(servicio s){
        servicioservicio.eliminarservicio(s);
        return "redirect:/listarservicio";
    }
}
