package gmao.clinica.web;

import gmao.clinica.domain.caracteristicasfisicas;
import gmao.clinica.domain.equipo;
import gmao.clinica.domain.equipo_servicio;
import gmao.clinica.domain.equipoperiodicidad;
import gmao.clinica.domain.imagenes;
import gmao.clinica.domain.periodicidad;
import gmao.clinica.domain.servicio;
import gmao.clinica.domain.servicio_periodo;
import gmao.clinica.service.asignacionservice;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.imagenservice;
import gmao.clinica.service.inventarioservice;
import gmao.clinica.service.periodicidadservice;
import gmao.clinica.service.servicioservice;
import jakarta.validation.Valid;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import test.generadordenombre;

@Controller
@Slf4j
public class controlequipos {

    @Value("${ruta.carpeta.imagenes}")
    private String carpetaimagenes;

    @Autowired
    private imagenservice imservice;

    @Autowired
    private equiposervice equipservice;

    @Autowired
    private inventarioservice invenservice;

    @Autowired
    private periodicidadservice periodoservice;

    @Autowired
    private servicioservice sservice;

    @Autowired
    private servicioservice servicioserviceee;
    
    @Autowired
    private asignacionservice asigservice;
    

    ///***************
    ///***************
    ///***************
    ///***************
    @PostMapping("/guardarasignarservicioequipo")
    public String saveasignarservicioequipo(equipo e,
            @RequestParam("serviciodeservicio") String codigoservicio,
            Model modelo) {
        servicio entidadservicio = new servicio();
        entidadservicio.setCodigo(Integer.valueOf(codigoservicio));
        log.info("Entidad servicio "+entidadservicio);
        entidadservicio = servicioserviceee.buscarservicio(entidadservicio);
        log.info("entidad servicio: "+entidadservicio);
        log.info("Estas en el controladorequipos en el metodo guardarasignarservicioequipo; el codigo del servicio es: "+codigoservicio);
        System.out.println("El servicio es: " + entidadservicio);
        e = equipservice.buscararequipo(e);
        e.setEstado("asignado");
        System.out.println("El equipo es: " + e);
        e.setRelacionservicio(entidadservicio);
        equipservice.guardarequipo(e);
        var lista = equipservice.listarequipo();
        modelo.addAttribute("listaequiposervicio", lista);
        return "redirect:/listarequipos";
    }

    @GetMapping("/busquedaporQuery")
    public String busquedaquery(
            Model modelo,
            @RequestParam("buscartexto") String textoabuscar) {
        List<Object[]> resultados = equipservice.findEquiposByTipoServicio(textoabuscar);
//        List<String> muestra = new ArrayList<>();
        List<Map<String, String>> muestra1 = new ArrayList<>();
        for (Object[] fila : resultados) {
            Map<String, String> equipo = new HashMap<>();
            equipo.put("descripcion", (String) fila[0]);
            equipo.put("inventario", (String) fila[1]);
            equipo.put("ubicacion", (String) fila[2]);
            equipo.put("periodicidad", (String) fila[3]);
            equipo.put("tipoServicio", (String) fila[4]);
            equipo.put("estado", (String) fila[5]);

            muestra1.add(equipo);
        }
        log.info("la muestra es: " + muestra1);
        modelo.addAttribute("consultas", muestra1);
        return "prueba/listaconsultasespecialesquery";
    }

    @GetMapping("/ventanaequipo")
    public String registroequipo(
            equipo e, 
            Model modelo) {
        return "redirect:/listarequipos";
    }

    @PostMapping("/guardarequipo")
    public String guardarequipo(
            @Valid equipo e,
            Errors errores, Model modelo,
            @RequestParam("imagenequipo") MultipartFile rutaequipo,
            @RequestParam("voltaje") String voltaje,
            @RequestParam("corriente") String corriente,
            @RequestParam("frecuencia") String frecuencia,
            @RequestParam("seleccionservicio") String selecasignacione)
            throws IOException {
        if (errores.hasErrors()) {
            modelo.addAttribute("equipo", e);
            return "equipos/formularioregistro";
        }
        if(voltaje == null || voltaje.isEmpty()){
            System.out.println("Voltaje esta vacio");
        }if(corriente == null || corriente.isEmpty()){
            System.out.println("Corriente esta vacio");
        }if(frecuencia == null|| frecuencia.isEmpty()){
            System.out.println("frecuencia esta vacio");
        }
        log.info("El codigo de asignacion es: "+selecasignacione);
        System.out.println("El codigo de la seleccion es: "+selecasignacione);
        System.out.println("El voltaje es: " + voltaje);
        System.out.println("La corriente es: " + corriente);
        System.out.println("La frecuencia es: " + frecuencia);
        e.setEstado("no asignado");
        imagenes ima = new imagenes();
        String f = e.getFecha().toString();
        System.out.println("la fecha es: "+f);
        generadordenombre gn = new generadordenombre();
        String name1 = gn.generarnombreautomatico();
        String extensioname1 = gn.hallarextensionnombre(rutaequipo.getOriginalFilename());
        String nombreyextesion = gn.unirnombre(name1, extensioname1);
        ima.setNombreimagen(name1);
        ima.setRuta(carpetaimagenes);
        ima.setPatch(carpetaimagenes);
        System.out.println("la ruta del equipo es: " + rutaequipo.getOriginalFilename());
        ima.setEquipoimagen(e);
        equipservice.guardarequipo(e);
        System.out.println("******");
        System.out.println("EL equipo registrado es: " + e);
        log.info(nombreyextesion);
        log.info(name1 + " - " + extensioname1);
        log.info(rutaequipo.getOriginalFilename());
        Path path = Paths.get(carpetaimagenes + nombreyextesion);
        Files.copy(rutaequipo.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        return "redirect:/listarequipos";
    }

    @GetMapping("/listarequipos")
    public String listaequipos(Model modelo, equipo e) {
        var listaequipo = equipservice.listarequipo();
        modelo.addAttribute("equipo", listaequipo);
        return "equipos/listaequipos";
    }

    @GetMapping("/agregarequipo")
    public String agregaequipo(equipo e,Model modelo) {
        var lis = asigservice.listaasignacion();
        modelo.addAttribute("serviciosregistrados", lis);
        return "equipos/formularioregistro";
    }

    @GetMapping("/editarequipo/{codigo}")
    public String editarequipos(equipo e, Model modelo) {
        e = equipservice.buscararequipo(e);
        modelo.addAttribute("equipo", e);
        return "equipos/formularioregistro_1";
    }

    @GetMapping("/eliminarequipos")
    public String eliminarequipo(equipo e) {
        equipservice.eliminarequipo(e);
        return "redirect:/listarequipos";
    }

    //prueba no hace nada
    private void clasecaracteristicafisicas() {
        equipo e = new equipo();
        List<caracteristicasfisicas> lcf = new ArrayList<>();
        e.setListacarateristicasfisicas(lcf);
        System.out.println("el equipo es: " + e);
    }

    @GetMapping("/asignarperiodo")
    public String asignaperiodoalequipo(equipo e, Model modelo) {
        e = equipservice.buscararequipo(e);
        modelo.addAttribute("equipo", e);
        var listperiodo = periodoservice.listaperiodicidad();
        System.out.println("el equipo es: " + e);
        modelo.addAttribute("periodo", listperiodo);
        return "asignarequipoperiodicidad/formularioequipoperiodicidad";
    }

    @PostMapping("/guardarasignarservicioequipo11")
    public String saveasignarservicioequipo111(equipo e,
            @RequestParam("serviciodeservicio") String servicio,
            Model modelo) {
        equipo_servicio res = new equipo_servicio();
        e = equipservice.buscararequipo(e);
        int codservicio = Integer.parseInt(servicio);
        servicio_periodo sp = new servicio_periodo();
        return "prueba/listaasignarequiposervicio";
    }

    @PostMapping("/guardarasignacionperiodoequipo")
    public String guardaperiodequipo(equipo e,
            @RequestParam("selecionperiodo") String periodo,
            periodicidad p,
            equipoperiodicidad ep) {
        System.out.println("El equipo es: \n" + e);
        System.out.println("El periodo es: \n" + periodo);
        Integer codigoperiodo = Integer.valueOf(periodo);
        p.setCodigo(codigoperiodo);
        e = equipservice.buscararequipo(e);
        p = periodoservice.buscarperiodicidad(p);
        System.out.println("Busqueda del equipo: \n" + e);
        System.out.println("Busqueda del periodicidad: \n" + p);
        return "redirect:/listadeguardado";
    }

    @GetMapping("/listadeguardado")
    public String ventanalistapruebavisualizacion(equipoperiodicidad ep, Model modelo) {
        equipo e = new equipo();
        e.setCodigo(1);
        var equipoprueba = equipservice.buscararequipo(e);
        return "prueba/listapruebavisualizacion";
    }

    @GetMapping("/agregarelacionequipoperiodo")
    public String addrelacionequipoperiodo(equipo e) {
        return "redirect:/agregarequipo";
    }
    
    
    //<img th:src="@{'/upload/'+${'CARPETA/2rIznCGNOs.png'}}">
}
