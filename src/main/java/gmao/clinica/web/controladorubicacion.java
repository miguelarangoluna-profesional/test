package gmao.clinica.web;

import gmao.clinica.domain.ubicacion;
import gmao.clinica.service.ubicacionservice;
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
public class controladorubicacion {

    @Autowired
    private ubicacionservice ubiservice;

    @GetMapping("/ventanaubicacion")
    public String ventanaubicacion(ubicacion u, Model modelo) {
        var listaubicacion = ubiservice.listaubicacion();
        modelo.addAttribute("ubicacion", listaubicacion);
        return "ubicacion/listaubicacion";
    }

    @GetMapping("/listaubicacion")
    public String listubicacion(Model modelo) {
        var listaubicacion = ubiservice.listaubicacion();
        modelo.addAttribute("ubicacion", listaubicacion);
        return "ubicacion/listaubicacion";
    }

    @GetMapping("/agregarubicacion")
    public String addubicacion(ubicacion u, Model modelo) {
        return "ubicacion/formularioubicacion";
    }

    @PostMapping("/guardarubicacion")
    public String saveubicacion(ubicacion u, Model modelo) {
        ubiservice.guardarubicacion(u);
        return "redirect:/listaubicacion";
    }

    @GetMapping("/editarubicacion/{codigo}")
    public String editarubi(ubicacion u, Model modelo) {
        u= ubiservice.buscarubicacion(u);
        modelo.addAttribute("ubicacion", u);
        return "ubicacion/formularioubicacion";
    }

    @GetMapping("/eliminarubicacion")
    public String deleteubi(ubicacion u,Model modelo) {
        ubiservice.eliminarubicacion(u);
        return "redirect:/listaubicacion";
    }

}
