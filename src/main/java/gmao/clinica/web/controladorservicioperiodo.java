package gmao.clinica.web;

import gmao.clinica.domain.periodicidad;
import gmao.clinica.domain.servicio;
import gmao.clinica.domain.servicio_periodo;
import gmao.clinica.service.periodicidadservice;
import gmao.clinica.service.servicioperiodoservice;
import gmao.clinica.service.servicioperiodoserviceimplements;
import gmao.clinica.service.servicioservice;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Slf4j
public class controladorservicioperiodo {

    servicio se = new servicio();

    periodicidad pe = new periodicidad();

    @Autowired
    private periodicidadservice pservice;

    @Autowired
    private servicioservice servicioservi;

    @Autowired
    private periodicidadservice periodoservice;

//    @Autowired
//    private servicioperiodoservice servicioperiodoservice; 

//    @Autowired
//    private servicioperiodoserviceimplements servicioimplements;

    @GetMapping("/listaservicioperiodo")
    public String listservicioperiodo(servicio_periodo sp, Model modelo) {
//        var listageneral = servicioperiodoservice.listaservicioperiodo();
//        modelo.addAttribute("servicioperiodo", listageneral);
//        log.info("la lista de registro servicio periodo es: ", listageneral);
        return "relacionservicioperiodo/listaservicioperiodo";
    }

    @PostMapping("/guardarservicioperiodo")
    public String saveservicioperiodo(
            servicio_periodo sp,
            Model modelo,
            @RequestParam("nombreservicio") String nameservicio,
            @RequestParam("nombreperiodo") String nameperiodo) {
        int codser = Integer.parseInt(nameservicio);
        int codper = Integer.parseInt(nameperiodo);
        pe.setCodigo(codper);
        se.setCodigo(codser);
        pe = periodoservice.buscarperiodicidad(pe);
        se = servicioservi.buscarservicio(se);
//        sp.setServicio(se);
//        sp.setPeriodicidad(pe);
//        servicioperiodoservice.guardarservicioperiodo(sp);
        log.info("El registro es: " + sp + "\n " + nameperiodo + "\n " + nameservicio);
        return "redirect:/listaservicioperiodo";
    }

    @GetMapping("/registrarservicioperiodo")
    public String registrarservicioperiodo(servicio_periodo sp, Model modelo) {
        var listaservicio = servicioservi.listarservicio();
        var listaperiodo = periodoservice.listaperiodicidad();
        modelo.addAttribute("listaservicio", listaservicio);
        modelo.addAttribute("servicioperiodo", sp);
        modelo.addAttribute("listaperiodo", listaperiodo);
        return "relacionservicioperiodo/formularioservicioperiodo";
    }
    
    @GetMapping("/eliminarservicioperiodo")
    public String eliminarservicioper(servicio_periodo sp, Model modelo){
//        servicioperiodoservice.eliminarservicioperiodo(sp);
        return "redirect:/listaservicioperiodo";
    }
    
    

}
