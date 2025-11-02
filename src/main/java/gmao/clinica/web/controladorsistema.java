package gmao.clinica.web;

import gmao.clinica.domain.sistema;
import gmao.clinica.service.sistemaservice;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;




@Controller
@Slf4j
public class controladorsistema {
    
    @Autowired
    private sistemaservice sservice;
    
    @GetMapping("/listasistema")
    public String listadesistema(sistema s, Model modelo){
        var listasistema = sservice.listasistema();
        modelo.addAttribute("listsistema", listasistema);
        return "sistema/listasistema";
    }
    
    @GetMapping("/ventanaregistrosistema")
    public String registrarsistema(){
        return "redirect:/listasistema";
    }
    
    @GetMapping("/agregarsistema")
    public String addsistema(sistema s, Model modelo){
        return "sistema/formulariosistema";
    }
    
    @PostMapping("/guardarsistema")
    public String savesistema(sistema s, Model modelo){
        sservice.guardarsistema(s);
        return "redirect:/listasistema";
    }
    
    @GetMapping("/eliminarsistema")
    public String deletsistema(sistema s){
        sservice.eliminarsistema(s);
        return "redirect:/listasistema";
    }
    
    @GetMapping("/editarsistema/{codigo}")
    public String editsistema(sistema s,Model modelo){
        System.out.println("codigo de sistema: "+s);
        s = sservice.buscarsistema(s);
        modelo.addAttribute("sistema", s);
        return "sistema/formulariosistema";
    }
    
}