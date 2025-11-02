/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.imagenes;
import gmao.clinica.domain.prueba;
import gmao.clinica.domain.registrafecha;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.imagenservice;
import gmao.clinica.service.registrafechaservice;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.Locale;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import test.generadordenombre;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controlimagenes {

//    generadordenombre gn = new generadordenombre();
    SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);

    @Value("${ruta.carpeta.imagenes}")
    private String carpetaimagenes;

    @Autowired
    private equiposervice eservice;
    
    @Autowired
    private registrafechaservice rservice;
    
    @Autowired
    private imagenservice iservice;

    @GetMapping("/registrarimagene")
    public String registraimagen() {
        return "redirect:/";
    }

    @PostMapping("/guardarimagen")
    public String guardaimagen(imagenes i, @RequestParam("cargueimagen") MultipartFile archivoimagen) throws IOException {
        generadordenombre gn = new generadordenombre();
        System.out.println("El nombre generado aleatoriamente es:\n" + gn.generarnombreautomatico());
        gn.hallarextensionnombre("miguel.arango");
        System.out.println("El extension del archivo del nombre enviado es: \n" + gn.hallarextensionnombre("miguel.arango"));
        gn.unirnombre(carpetaimagenes, carpetaimagenes);
        archivoimagen.getOriginalFilename();
        String nombre = "imagen1";
        Path paquete = Paths.get(carpetaimagenes + nombre);
        Files.copy(archivoimagen.getInputStream(), paquete, StandardCopyOption.REPLACE_EXISTING);
        return "redirect:/";
    }

    @GetMapping("/muestraimagen/{codigo}")
    public String visualizaimage(equipo e, Model modelo) {
        SimpleDateFormat sdf = new SimpleDateFormat("DD/MM/YYYY", Locale.ENGLISH);
        
        e = eservice.buscararequipo(e);
        Date fe = new Date();
//        String fechaconsulta = e.getFecha();
        LocalDate fechaconsulta = e.getFecha();
        log.info(fechaconsulta.toString());
        log.info(e.toString());
        generadordenombre gn = new generadordenombre();
        System.out.println("El nombre generado aleatoriamente es:\n" + gn.generarnombreautomatico());
        gn.hallarextensionnombre("miguel.arango");
        System.out.println("El extension del archivo del nombre enviado es: \n" + gn.hallarextensionnombre("miguel.arango"));
        String nombre = gn.generarnombreautomatico();
        String extension = gn.hallarextensionnombre("miguel.png");
        System.out.println("el nombre combinado es: \n" + gn.unirnombre(nombre, extension));
        log.info(e.toString());
        e = eservice.buscararequipo(e);
        modelo.addAttribute("equipo", e);
        modelo.addAttribute("equip", e.getDescripcion());
        System.out.println("el nombre a buscar es: " + "DAvvuSicSj.png");
        return "muestraimagen/visualizacion";
    }

    
    @GetMapping("/agregarfecha")
    public String addfecha(){
        return "redirect:/registrofecha";
    }
            
            
    @PostMapping("/guardarimagenequipo")
    public String subirimagen(equipo e, Model modelo, @RequestParam("imagenequipo") MultipartFile rutaequipo) throws IOException {

        imagenes ima = new imagenes();
        generadordenombre gn = new generadordenombre();
        String name1 = gn.generarnombreautomatico();
        String extensioname1 = gn.hallarextensionnombre(rutaequipo.getOriginalFilename());
        String nombreyextesion = gn.unirnombre(name1, extensioname1);
        ima.setCodigo(e.getCodigo());
        ima.setNombreimagen(name1);
        ima.setRuta(carpetaimagenes);
        ima.setPatch(carpetaimagenes);
        System.out.println("la ruta del equipo es: " + rutaequipo.getOriginalFilename());
        ima.setEquipoimagen(e);
        iservice.guardarimagen(ima);
//        eservice.guardarequipo(e);
        System.out.println("******");
        System.out.println("EL equipo registrado es: " + e);
        log.info(nombreyextesion);
        log.info(name1 + " - " + extensioname1);
        log.info(rutaequipo.getOriginalFilename());
        Path path = Paths.get(carpetaimagenes + nombreyextesion);
        Files.copy(rutaequipo.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        return "redirect:/";
    }
    
    
    @PostMapping("/guardarfechaprueba")
    public String guardarfecha(registrafecha rf, Model modelo){
        log.info(rf.toString());
        rservice.guardarfecha(rf);
        return "redirect:/listafecha";
    }

    //prueba para subir imagen con las opciones de fechas
    @GetMapping("/subirimagen/{codigo}")
    public String cargarimagen(registrafecha rf, Model modelo,equipo e) {
        
        modelo.addAttribute("registrofecha",rf);
        return "redirect:/listafecha"; 
    }

    
    @GetMapping("/listafecha")
    public String listafechas(registrafecha rf, Model modelo){
        var lista = rservice.listarfecha();
        log.info(lista.toString());
        modelo.addAttribute("listafechas",lista);
        return "muestraimagen/listaregistrofechas";
    }
    
    @GetMapping("/registrofecha")
    public String registrarfecha(registrafecha rf, Model modelo){
        modelo.addAttribute("registrofecha", rf);
        return "muestraimagen/formulariospruebafecha";
    }
    
    
    @GetMapping("/modificarfecha/{codigo}")
    public String modificafecha(registrafecha rf, Model modelo){
        rf = rservice.buscarfecha(rf);
        modelo.addAttribute("registrofecha", rf);
        return "muestraimagen/formulariospruebafecha";
    }
    /*
        //prueba para subir imagen con las opciones de fechas
    @GetMapping("/subirimagen/{codigo}")
//    public String cargarimagen(equipo e,Model modelo){
    public String cargarimagen(registrafecha rf, Model modelo) {
        fx = rservice.buscarfecha(rf);
        log.info(p.toString());
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/YYYY", Locale.ENGLISH);
        p = eservice.buscararequipo(p);
        Date fe = new Date();
        String fex = sdf1.format(fe);
        System.out.println("fex : \n" + fex);
        String fechaconsulta = e.getFecha();
        modelo.addAttribute("fecha1", fe);
        log.info(fex);
        log.info(fe.toString());
        log.info(fechaconsulta);
        log.info(e.toString());
        modelo.addAttribute("equipo", e);
//        return "muestraimagen/formulariosubirimagen";
        return "muestraimagen/formulariospruebafecha";
    }

    */
    
    @GetMapping("/generarnombre")
    public String generarname() {
        generadordenombre gn = new generadordenombre();
        gn.generarnombreautomatico();
        return "redirect:/";
    }

    public void asignarnombreimagen() {
        String nombre;
    }

}
