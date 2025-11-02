package gmao.clinica.web;

import gmao.clinica.domain.actividad;
import gmao.clinica.domain.sistema;
import gmao.clinica.service.actividadservice;
import gmao.clinica.service.sistemaservice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Slf4j
public class controladoractividad {

    @Autowired
    private actividadservice acservice;

    @Autowired
    private sistemaservice sservice;


    @GetMapping("/listactividades")
    public String listadeactividades(actividad a, Model modelo) {
        log.info("Consulta en el controladoractividad");
        var listact = acservice.listaractividad();
        
        log.info("lista "+listact);
//        for(actividad ac:listact){
//            System.out.println("actividades: "+ac+"\n "
//                    + "sistema: "+ac.getSistma().getDescripcion());
//            
//        }
        List<Object[]> listasistemaactividad = sservice.findactividadsistema();
        log.info(" ======= " + listasistemaactividad);
        List<Map<String, String>> elemento = new ArrayList<>();
        for (Object[] o : listasistemaactividad) {
            Map<String, String> ac = new HashMap<>();
            ac.put("Codigo", Integer.toString((Integer) o[0]));
            ac.put("Sistema", (String) o[1]);
            ac.put("Fecha", (String) o[2]);
            ac.put("Actividad", (String) o[3]);
            ac.put("Codigoactividad", Integer.toString((Integer)o[4]));
            elemento.add(ac);
            System.out.println("elementos: "+elemento);
        }

        log.info("mensaje del elemento: " + elemento);
        List<Object[]> listactividadservicio = sservice.buscaractividadyserviciosistema();

        List<Map<String, String>> listactsis = new ArrayList<>();

        //Prueba no esta haciendo nada
        for (Object[] ob : listactividadservicio) {
            Map<String, String> lista = new HashMap<>();
            lista.put("Codigo", Integer.toString((Integer) ob[0]));
            lista.put("Actividad", (String) ob[1]);
            lista.put("Sistema", (String) ob[2]);
            listactsis.add(lista);
        }

        System.out.println("listactsis:  " + listactsis);

        System.out.println("Elemento: " + elemento);
        System.out.println("*************");
        System.out.println("*************");
//        modelo.addAttribute("listadeactividades", listact);
        modelo.addAttribute("listadeactividades", elemento);
        return "actividad/listactividad";
    }

    @GetMapping("/ventanadeactividades")
    public String ventana_actividades(actividad a) {
        return "redirect:/listactividades";
    }

    @GetMapping("/agregaractividad")
    public String addactividad(actividad a, Model modelo) {
        var listasistema = sservice.listasistema();
        modelo.addAttribute("sistema", listasistema);
        return "actividad/formularioactividad";
    }

    @PostMapping("/guardaractividad")
    public String saveactividad(actividad a, sistema si,
            @RequestParam("selectsistema") String selecionsistema) {
//        s = new sistema();
//        s.setCodigo(codigosistema);
//        acservice.guardaractividad(a);

        int codigosistema = Integer.parseInt(selecionsistema);
        si.setCodigo(codigosistema);
        System.out.println("recibe de actividad " + a);
        acservice.listaractividad();
        System.out.println("actividad buscada es: " + a);
        log.info("*** " + a);

        a.setSistma(si);
        acservice.guardaractividad(a);
        log.info("el sistema es: " + a + " " + selecionsistema);
//        return "redirect:/";
        return "redirect:/listactividades";
    }

    @GetMapping("/eliminaractividad")
    public String deletactividad(actividad a) {
        log.info("El elemento a eliminar es: " + a);
        acservice.eliminaractividad(a);
        return "redirect:/listactividades";
    }

    @GetMapping("/editaractividad/{codigo}")
    public String editactividad(actividad a, Model modelo) {
        a = acservice.buscaractividad(a);
        log.info("actividad " + a);
        System.out.println("actividad " + a);
        modelo.addAttribute("actividad", a);
        return "actividad/formularioactividad";
    }
}
