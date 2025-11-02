package gmao.clinica.web;

import gmao.clinica.domain.reporte;
import gmao.clinica.service.reporteservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@Slf4j
public class controladorreporte {

    @Autowired
    private reporteservice reportservice;

    @GetMapping("/ventanareportes1")
    @ResponseBody
    public String reporte1(Model modelo) {
        System.out.println("estas en la ventana reportes");
        var listareporte = reportservice.listareporte();
        System.out.println("lista reporte: " + listareporte);
        modelo.addAttribute("lista", listareporte);
        return "mensaje" + listareporte;
    }

    @GetMapping("/listarreportes")
    public String listareportes(Model modelo) {
        System.out.println("lista de reportes");
        var lista = reportservice.listareporte();
        log.info("lista del reporte: " + lista);
        for (reporte r : lista) {
            System.out.println("la lista es: " + r);
        }
        modelo.addAttribute("lista", lista);
        return "reporte/listareporte";
    }

    @GetMapping("/ventanareportes")
    public String reporte(Model modelo) {
        System.out.println("estas en la ventana reportes");
        var listareporte = reportservice.listareporte();
        System.out.println("lista reporte: " + listareporte);
        modelo.addAttribute("lista", listareporte);
        return "redirect:/listarreportes";
    }

    @GetMapping("/editareporte/{codigo}")
    public String editareportes(reporte r, Model modelo) {
        r = reportservice.buscareporte(r);
        var report = r;
        modelo.addAttribute("reporte", report);
        return "reporte/formularioreporte";
    }

    @GetMapping("/eliminareporte")
    public String deletereporte(reporte r) {
        reportservice.eliminareporte(r);
        return "redirect:/listarreportes";
    }

    @PostMapping("/guardareportes")
    public String guardareporte(@Valid reporte r, Errors errores) {
        if (errores.hasErrors()) {
            return "reporte/formularioreporte";
        }   
        System.out.println("reporte metodo guardar " + r);
        reportservice.guardareporte(r);
        return "redirect:/listarreportes";
    }

}
