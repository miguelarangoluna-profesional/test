package gmao.clinica.web;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
@Slf4j
public class controlequipoprueba {
    
//    private 
    
    @GetMapping("/prueba")
    public String pruebaequipo(){
        
        return "equipo/formularioregistro";
    }
}
