package gmao.clinica.web;

import gmao.clinica.domain.OpcionCheckbox;
import gmao.clinica.domain.actividad;
import gmao.clinica.domain.opciones;
import gmao.clinica.domain.practica;
import gmao.clinica.domain.prueba;
import gmao.clinica.service.actividadservice;
import gmao.clinica.service.sistemaservice;
import gmao.clinica.test.desfragmentarmensaje;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controladorprueba {

    @Autowired
    private actividadservice actividadservice;

    @Autowired
    private sistemaservice sistemservice;

    prueba pru = new prueba();
    List<prueba> listap = new ArrayList<>();

    @GetMapping("/ventanaprueba")
    public String ventanaprueba(prueba p) {
        return "prueba/formularioprueba";
    }

    @PostMapping("/guardarprueba")
    public String guardarprueba(prueba pr) {
        List<prueba> p = new ArrayList<>();
        pru = pr;
        p.add(pr);
        System.out.println("lista prueba: " + p);
        return "redirect:/listaprueba";
    }

    @PostMapping("/guardarprueba2")
    public String guardarprueba2(prueba pr,
            @RequestParam("accion") String accion,
            @RequestParam("ruta") MultipartFile nombrearchivo)
            throws IOException {
        List<prueba> p = new ArrayList<>();
        pru = pr;
        p.add(pr);
        System.out.println("la accion es: " + accion);
        System.out.println("lista prueba: " + p);
        System.out.println("El tamaño del archivo es: " + nombrearchivo.getSize());
        System.out.println("El getInputStream es: " + nombrearchivo.getInputStream());

        return "redirect:/listaprueba";
    }

    @GetMapping("/listaprueba")
    public String listarprueba(Model modelo) {
        listap.add(pru);
        modelo.addAttribute("listaprueba", listap);
        return "prueba/listaprueba";
    }

    @GetMapping("/editarprueba/{nombre}")
    public String editartext(prueba p, Model modelo) {

        return "principal/index";
    }

    @GetMapping("/pruebauno")
    public String prueba1(prueba p, Model modelo, @RequestParam("mensaje") String evento) {
        System.out.println("el mensaje es: " + evento);
        modelo.addAttribute("mensaje", evento);
        return "prueba/paginaprueba";
    }

    @GetMapping("/pruebados")
    public String prueba2(prueba p, Model modelo, @RequestParam("mensajeuno") String evento) {
        System.out.println("el mensaje es: " + evento);
        modelo.addAttribute("mensaje1", evento);
        return "prueba/paginaprueba";
    }

    @GetMapping("/pruebatres")
    public String prueba3(prueba p, Model modelo, @RequestParam("mensajedos") String evento, @RequestParam("nombre") String texto) {
        System.out.println("el mensaje es: " + evento);
        modelo.addAttribute("mensajedeltexto", texto);
        modelo.addAttribute("mensaje2", evento);
        return "prueba/paginaprueba";
    }

    @GetMapping("/pruebacuatro/{nombre}")
    public String prueba4(prueba p, Model modelo) {

//        System.out.println("el mensaje es: "+evento);
//        modelo.addAttribute("mensajedeltexto", texto);
        modelo.addAttribute("mensaje2", p);
        return "prueba/paginaprueba";
    }

    @GetMapping("/guardarprueba1")
    public String guardaprueba1(prueba p) {
        System.out.println("los datos de la persona son: " + p);
        return "prueba/paginaprueba";
    }

    @GetMapping("/usuario/{salario}")
    public String pruebapersona(prueba per) {
        System.out.println("la prueba es: " + per);
        return "prueba/paginaprueba";
    }

    @GetMapping("/guardarprueba5")
    public String guardaprueba5(prueba p) {
        System.out.println("los datos de la persona son: " + p);
        return "prueba/paginaprueba";
    }

    @GetMapping("/validacion")
    public String formulario(Model modelo) {
//        var es = "si";
//        e.setEsta("si");
//        e.setTexto1("nombre");
//        e.setTexto2("apellido"); 
//        e.setTexto3("correo");
//        System.out.println("estado es: "+e);
//        modelo.addAttribute("estado1", e);

        boolean condicion = true;
        modelo.addAttribute("condicion", condicion);
        return "prueba/validacionformulario";
    }

    @PostMapping("/pruebaformulario")
    public String pruebaformulario(prueba p, Model modelo) {
        modelo.addAttribute("prueba", p);
        System.out.println("los datos registrados son: " + p);
        return "principal/index_1";
    }

    @GetMapping("/pruebaelementosvacios")
    public String pruebaelementnull(prueba p, Model modelo) {
        log.info("la entidad prueba es:\n " + p);
//        p.setCodigo(1234);
//        p.setNombre("miguel");
//        p.setApellido("arango");
//        prueba pr = new prueba();

        List<String> pr = new ArrayList<>();
        List<prueba> prue = new ArrayList<>();
        List<prueba> prue1 = new ArrayList<>();
        prue1.add(new prueba("miguel", "arangoluna"));
//        prue1.add(new prueba("","arango luna"));
        prue.add(new prueba("Miguel", "Arango"));
        prue.add(new prueba("David", "Arango"));
        prue.add(new prueba("Javier", "Arango"));
        prue.add(new prueba("Victor", "Arango"));
        prue.add(new prueba("sebastian", ""));
        var listaprueba = p.toString();

        modelo.addAttribute("listaprueba", prue);
        modelo.addAttribute("listaprueba1", prue1);

        log.info("lista prueba1\n" + prue1);
        return "prueba/paginaprueba";
    }

    @PostMapping("/formulario")
    public String procesarFormulario(List<OpcionCheckbox> opciones, Model model) {
        // Aquí puedes procesar las opciones seleccionadas
        model.addAttribute("opcionesSeleccionadas", opciones);
        return "prueba/formulariopcioncheckbox";
    }

    @GetMapping("/pruebaopciones")
    public String pruebapractica(Model modelo, opciones op, actividad a) {
        List<opciones> listaopciones = new ArrayList<>();
        opciones opc = new opciones("multimetro", "medidor electrico", true);
        opciones opc1 = new opciones("Televisor", "medidor señales", true);
        opciones opc2 = new opciones("Osciloscopio", "medidor electrinocica y electrica", true);
        listaopciones.add(opc);
        listaopciones.add(opc1);
        listaopciones.add(opc2);

        var listactividades = actividadservice.listaractividad();
        System.out.println("****** Lista de actividades:\n" + listactividades);

//        modelo.addAttribute("opciones",op);
        modelo.addAttribute("actividades", listactividades);
        System.out.println("lista de actividades " + listaopciones);
        return "prueba/plantillaprueba";
    }

    @PostMapping("/guardarpruebaopciones")
    public String savepruebapractica(opciones o, actividad a) {
        System.out.println("las opciones son:\n " + o);
        System.out.println("lista de actividades:\n " + a);
        System.out.println("las actividades son: " + a.getDescripcionactividad());
        return "redirect:/";
    }

    @PostMapping("/guardarpruebaopciones1")
    public String savepruebapractica1(
            @RequestParam Map<Long,String> seleccion, 
            actividad a) {
       desfragmentarmensaje desfragmentar = new desfragmentarmensaje();
        System.out.println("***********");
        System.out.println("***********");
        System.out.println("***********");
        System.out.println("***********");
        System.out.println("Los elementos seleccionados son:\n " + seleccion);
        System.out.println("Las actividades son:\n " + a);
        System.out.println("La actividad " + a.getDescripcionactividad());
        System.out.println("Tiene un tamaño de: \n" + seleccion.size());
        System.out.println("Opciones: \n" + seleccion);
        List<String> listamapa = new ArrayList<>();
        String men = seleccion.toString();
        String[] desc = men.split("\\,");
        System.out.println("Men "+men);
        desfragmentar.descomponermensaje(men);
        Map<Long, String> seleccionConvertida = new HashMap<>(); //plantillaprueba.html
        
        List<String> lista = new ArrayList<>();
        for (Map.Entry<Long, String> entry : seleccion.entrySet()){
            System.out.println("Entry|\n "+entry);
            String mensaje = entry.getValue();
            lista.add(mensaje);
        }
        
        for (String entry : desc ){
            System.out.println("Prueba ||| \n "+entry);
            
        }
        
        for (int i=0;i<desc.length;i++){
            System.out.println(i+" *** Posición |||| \n "+desc[i]);
        }
        
//        System.out.println("seleccionconvertir \n"+selecionconvertir.get("dato").toString());
        System.out.println("la lista es: \n******: "+lista.get(0));
        return "redirect:/";
    }

    @GetMapping("/formulario_checkbox")//List<OpcionCheckbox> opciones
    public String mostrarformulario(Model modelo,
            @ModelAttribute("prueba") prueba p,
            prueba pr,
            opciones ob) {

        List<OpcionCheckbox> opciones1 = new ArrayList<>();
        opciones opc = new opciones("multimetro", "medidor electrico", true);
        opciones opc1 = new opciones("Televisor", "medidor señales", true);
        opciones opc2 = new opciones("Osciloscopio", "medidor electrinocica y electrica", true);

        opciones1.add(new OpcionCheckbox("Opcion 1", "Texto para presentar en la opción 1", false));
        opciones1.add(new OpcionCheckbox("Opcion 2", "Texto para presentar en la opción 2", false));
        opciones1.add(new OpcionCheckbox("Opcion 3", "Texto para presentar en la opción 3", true));

        List<OpcionCheckbox> opciones2 = Arrays.asList(
                new OpcionCheckbox("Opcion 4", "Dato 1", false),
                new OpcionCheckbox("Opcion 5", "Dato 2", false),
                new OpcionCheckbox("Opcion 6", "Dato 3", false),
                new OpcionCheckbox("Opcion 7", "Dato 4", false)
        );

        pru.setNombre("Miguel Arcadio");
        pru.setApellido("Arango Luna");
        pru.setCodigo(12402047);
        pru.setCorreo("miguelarango3777@hotmail.com");
        pru.setFecha("2024-12-14");
        var objetoprueba = pru;

        List<practica> listaprueba = new ArrayList<>();
        practica p1 = new practica(12726373, "Maria Waldina", "Arango Mulford", 3000000.);
        practica p2 = new practica(93847374, "David Daniel", "Arango Luna", 3500000.);
        practica p3 = new practica(85342533, "Javier Ignacio", "Arango Luna", 3800000.);
        practica p4 = new practica(75647574, "Victor Alejandro", "Arango Luna", 3800000.);
        practica p5 = new practica(10038746, "Sebastian David", "Arango Martinez", 4000000.);
        listaprueba.add(p1);
        listaprueba.add(p2);
        listaprueba.add(p3);
        listaprueba.add(p4);
        listaprueba.add(p5);
        modelo.addAttribute("practica1", listaprueba);

        List<opciones> listaopciones = new ArrayList<>();
        listaopciones.add(opc);
        listaopciones.add(opc1);
        listaopciones.add(opc2);

        System.out.println("la informacion para la prueba es: " + objetoprueba);
        modelo.addAttribute("prueba", objetoprueba);
        modelo.addAttribute("opciones", opciones2);

        for (opciones op : listaopciones) {
            System.out.println("Opción: " + op.getNombre() + " Seleccionado: " + op.isSeleccionado());
        }
//        log.info("opciones"+opciones.toString());
//        System.out.println("opciones: "+opciones1);
//        return "redirect:/";
        return "prueba/formulariopcioncheckbox";
    }

}
