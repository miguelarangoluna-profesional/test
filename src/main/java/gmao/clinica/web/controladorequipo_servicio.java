package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.equipo_servicio;
import gmao.clinica.domain.servicio;
import gmao.clinica.service.equipo_servicio_service;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.servicioservice;
import jakarta.validation.Valid;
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
public class controladorequipo_servicio {

//    @Autowired
//    private equipo_servicio_service equiposervicioservice;
//    
    @Autowired
    private equiposervice equiposervice;
    
    @Autowired
    private servicioservice servicioservice;

    @GetMapping("/ventana_equipo_servicio")
    public String ventanaequipo_servicio(Model modelo) {
        return "redirect:/listar_equipo_servicios";
    }

    @GetMapping("/listar_equipo_servicios")
    public String listar_equipo_servicio(equipo_servicio es, Model modelo) {
//        var listaequiposercivio = equiposervicioservice.listarequipos_servicios();
        var listaequipo = equiposervice.listarequipo();
        var listaservicio = servicioservice.listarservicio();
        modelo.addAttribute("selecequipo",listaequipo);  
        modelo.addAttribute("seleccionservicio",listaservicio);
//        modelo.addAttribute("equipo_servicio", listaequiposercivio);
        return "relacionequiposervicio/listaequipo_servicio";
    }

    @GetMapping("/agregarequipo_servicio")
    public String addequiposervico(equipo_servicio es, Model modelo) {
        var listaequipo = equiposervice.listarequipo();
        var listaservicio = servicioservice.listarservicio();
        modelo.addAttribute("selecequipo",listaequipo);  
        modelo.addAttribute("selecservicio",listaservicio);
        return "relacionequiposervicio/formularioequiposervicio";
    }

    @PostMapping("/guardarequipo_servicio")
    public String guardar_equipo_servico(@Valid equipo_servicio es, Errors errores, Model modelo, @RequestParam("seleccionequipo") String codigoequipo, @RequestParam("seleccionservicio") String codigoservicio) {
        if (errores.hasErrors()) {
            return "relacionequiposervicio/formularioequiposervicio";
        }
        equipo e = new equipo();
        servicio s = new servicio();
//        equiposervicioservice.guardar_equipo_servicio(es);
        Integer codigoe= Integer.parseInt(codigoequipo);
        Integer codigos = Integer.parseInt(codigoservicio);
        e.setCodigo(codigoe);
        s.setCodigo(codigos);
        e= equiposervice.buscararequipo(e);
        s = servicioservice.buscarservicio(s);
//        es.setEquip(e);
//        es.setService(s);
//        equiposervicioservice.guardar_equipo_servicio(es);
        System.out.println("el equipo es: \n"+e+"\n y servicio es: \n"+s);
        System.out.println("El codigo del equipo es: "+codigoequipo);
        System.out.println("El codigo del servicio es: "+codigoservicio);
        return "redirect:/listar_equipo_servicios";
    }
    
    
    @GetMapping("/editarequipo_servicio/{codigo}")
    public String editarelacionequiposervicio(equipo_servicio es,Model modelo){
//        es= equiposervicioservice.buscar_equipo_servicio(es);
        System.out.println("el equipo es \n"+es);
        
        modelo.addAttribute("equipo_servicio", es);
//        System.out.println("la descripción "+es.getEquip().getDescripcion());
        return "relacionequiposervicio/formularioequiposervicio";
    }

    
    
}
