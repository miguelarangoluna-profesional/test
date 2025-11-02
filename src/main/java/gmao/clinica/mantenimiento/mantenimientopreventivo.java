package gmao.clinica.mantenimiento;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.responsable;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.responsableservice;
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
public class mantenimientopreventivo {

    @Autowired
    private responsableservice respservice;
    
    @Autowired
    private equiposervice equipservice;

    @GetMapping("/ventanaresponsable")
    public String registroresponsable(responsable r) {
        return "responsable/formularioresponsable";
    }

    @PostMapping("/guardaresponsable")
    public String saveresponsable(@Valid responsable s, Errors errores) {
        if (errores.hasErrors()) {
            return "responsable/formularioresponsable";
        }
        respservice.guardaresponsable(s);
        return "redirect:/listaresponsable";
    }

    @GetMapping("/listaresponsable")
    public String listaderesponsable(responsable r,Model modelo) {
        var listaresponsable = respservice.listaresponsable();
        modelo.addAttribute("responsable", listaresponsable);
        return "responsable/listaresponsable";
    }
    
    @GetMapping("/editaresponsable/{codigo}")
    public String editarresponsable(responsable r,Model modelo){
        r = respservice.encuentraresponsable(r);
        modelo.addAttribute("responsable", r);
        return "responsable/formularioresponsable";
    }
    
    @GetMapping("/eliminaresponsable")
    public String eliminaresponsable(responsable r){
        respservice.eliminaresponsable(r);
        return "redirect:/listaresponsable";
    }

    
    @GetMapping("/ventanaotrapreventivo")
    public String ventanapreventivoequipo(equipo e, responsable r, Model modelo){
        var lista= equipservice.listarequipo();
        var listaresponsable= respservice.listaresponsable();
        modelo.addAttribute("listaequipo", lista);
        modelo.addAttribute("listaresponsable", listaresponsable);
        return "preventivo/formulariopreventivo";
    }
    
    
    @PostMapping("/guardarpreventivo")
    public String addpreventivo(){
        System.out.println("Para guardar preventivo");
        
        return "preventivo/listapreventivo";
    }
    
    
    public void asignarpersonal() {
        
    }
    
    
    

}
