/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.actividad;
import gmao.clinica.domain.reporte;
import gmao.clinica.service.actividadservice;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.reporteservice;
import gmao.clinica.service.reporteservicio;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controladorgenerareportes {

    @Autowired
    private reporteservicio reportservice;

    @Autowired
    private equiposervice eservice;

    @Autowired
    private actividadservice aservice;
    
    
    @Autowired
    private reporteservice rservice;
    

    @GetMapping("/pruebareporteactividades")//FUNCIONA
    public String generareportedeactividades() {

        System.out.println("Iniciando la generación del reporte...");
        // Ruta externa donde guardar el archivo PDF
        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";

        // Obtener las actividades desde el servicio
        List<actividad> actividades = aservice.listaractividad();
        if (actividades == null || actividades.isEmpty()) {
            throw new RuntimeException("La lista de actividades está vacía o es nula.");
        }

        
        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(actividades);

        System.out.println("el datasource es: " + datasource.getData());
        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo", "Reporte de Prueba");

        // Cargar el reporte Jasper
        // InputStream jasperInputStream;
        InputStream rut = getClass().getResourceAsStream(rutaexterna);
        System.out.println("la ruta es: " + rut);

        //******
        System.out.println("*****========*******");
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportepdf/Cherry_1.jasper");
        System.out.println("***====");
        if (jasperInputStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo reporte.jasper en el classpath.");
        } else {
            System.out.println("El archivo reportd.jasper se cargó correctamente.");
        }
        System.out.println("***====*******");
        System.out.println("***====*******");
        System.out.println("***====*******");

        try {
            jasperInputStream = new ClassPathResource("/reportepdf/Cherry_1.jasper").getInputStream();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar el archivo reporte.jasper: " + e.getMessage(), e);
        }

        System.out.println("estamos aquí ****");

        JasperPrint jasperprint ;

        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }

        System.out.println("jasperpring.getName() : " + jasperprint.getName());
        System.out.println("datasource.getData() : " + datasource.getData());

        // Generar el PDF
        byte[] pdfreporte;
        try {
            
            pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
            System.out.println("pdfreporte: "+Arrays.toString(pdfreporte));
        } catch (JRException e) {
            throw new RuntimeException("Error al exportar el reporte a PDF: " + e.getMessage(), e);
        }

        System.out.println("****??????");
//        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
        // Crear el directorio si no existe
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        // Definir la ruta completa del archivo
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";

        // Guardar el reporte en un archivo
        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            fos.write(pdfreporte);
            fos.flush();
            System.out.println("Reporte guardado exitosamente en: " + filepath);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el archivo PDF: " + e.getMessage(), e);
        }

        System.out.println("Esta en esta clase: " + getClass());
        return "redirect:/";
    }
    
    @Value("${ruta.carpeta.imagenes}") // este proviene de application.properties
    private String rutacarpeta;
    
    @GetMapping("/pruebareporteactividades1")
    public String generareportedeactividades1() {

        System.out.println("Iniciando la generación del reporte...");
        // Ruta externa donde guardar el archivo PDF
        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";

        // Obtener las actividades desde el servicio
        List<actividad> actividades = aservice.listaractividad();
        if (actividades == null || actividades.isEmpty()) {
            throw new RuntimeException("La lista de actividades está vacía o es nula.");
        }

        for(actividad a : actividades){
            System.out.println("Actividades=====>>> : "+a.getCondicion()+" "+a.getFecha_registro());
        }
        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(actividades);

        System.out.println("el datasource es: " + datasource.getData());
        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo", "Reporte de Prueba");

        // Cargar el reporte Jasper
        // InputStream jasperInputStream;
        InputStream rut = getClass().getResourceAsStream(rutaexterna);
        System.out.println("la ruta es: " + rut);

        //******
        System.out.println("*****========*******");
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportepdfprueba/report2.jasper");
        System.out.println("***====");
        if (jasperInputStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo reporte.jasper en el classpath.");
        } else {
            System.out.println("El archivo reportd.jasper se cargó correctamente.");
        }
        System.out.println("***====*******");
        System.out.println("***====*******");
        System.out.println("***====*******");

        try {
            jasperInputStream = new ClassPathResource("/reportepdfprueba/report2.jasper").getInputStream();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar el archivo reporte.jasper: " + e.getMessage(), e);
        }

        System.out.println("estamos aquí ****");

        JasperPrint jasperprint ;

        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }

        System.out.println("jasperpring.getName() : " + jasperprint.getName());
        System.out.println("datasource.getData() : " + datasource.getData());

        // Generar el PDF
        byte[] pdfreporte;
        try {
            
            pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
            System.out.println("pdfreporte: "+Arrays.toString(pdfreporte));
        } catch (JRException e) {
            throw new RuntimeException("Error al exportar el reporte a PDF: " + e.getMessage(), e);
        }

        System.out.println("****??????");
//        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
        // Crear el directorio si no existe
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        // Definir la ruta completa del archivo
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";

        // Guardar el reporte en un archivo
        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            fos.write(pdfreporte);
            fos.flush();
            System.out.println("Reporte guardado exitosamente en: " + filepath);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el archivo PDF: " + e.getMessage(), e);
        }

        System.out.println("Esta en esta clase: " + getClass());
        return "redirect:/";
    }
    
    
    @GetMapping("/pruebareporteactividades2")
    public String generareportedeactividades2() {

        System.out.println("Iniciando la generación del reporte...");
        // Ruta externa donde guardar el archivo PDF
        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";

        // Obtener las actividades desde el servicio
        List<actividad> actividades = aservice.listaractividad();
        if (actividades == null || actividades.isEmpty()) {
            throw new RuntimeException("La lista de actividades está vacía o es nula.");
        }

        for(actividad a : actividades){
            System.out.println("Actividades=====>>> : "+a.getCondicion()+" "+a.getFecha_registro());
        }
        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(actividades);

        System.out.println("el datasource es: " + datasource.getData());
        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo", "Reporte de Prueba");

        // Cargar el reporte Jasper
        // InputStream jasperInputStream;
        InputStream rut = getClass().getResourceAsStream(rutaexterna);
        System.out.println("la ruta es: " + rut);

        //******
        System.out.println("*****========*******");
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportepdfprueba/report2.jasper");
        System.out.println("***====");
        if (jasperInputStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo reporte.jasper en el classpath.");
        } else {
            System.out.println("El archivo reportd.jasper se cargó correctamente.");
        }
        System.out.println("***====*******");
        System.out.println("***====*******");
        System.out.println("***====*******");

        try {
            jasperInputStream = new ClassPathResource("/reportepdfprueba/report2.jasper").getInputStream();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar el archivo reporte.jasper: " + e.getMessage(), e);
        }

        System.out.println("estamos aquí ****");

        JasperPrint jasperprint ;

        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }

        System.out.println("jasperpring.getName() : " + jasperprint.getName());
        System.out.println("datasource.getData() : " + datasource.getData());

        // Generar el PDF
        byte[] pdfreporte;
        try {
            
            pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
            System.out.println("pdfreporte: "+Arrays.toString(pdfreporte));
        } catch (JRException e) {
            throw new RuntimeException("Error al exportar el reporte a PDF: " + e.getMessage(), e);
        }

        System.out.println("****??????");
//        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
        // Crear el directorio si no existe
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        // Definir la ruta completa del archivo
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";

        // Guardar el reporte en un archivo
        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            fos.write(pdfreporte);
            fos.flush();
            System.out.println("Reporte guardado exitosamente en: " + filepath);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el archivo PDF: " + e.getMessage(), e);
        }

        System.out.println("Esta en esta clase: " + getClass());
        return "redirect:/";
    }
    
    @GetMapping("/pruebareporteactividades3")
    public String generareportedeactividades3(actividad ac,Model modelo,@RequestParam("tarea") String tarea) {

        System.out.println("atributo: "+tarea+"\n y la actividad es: "+ac+"\n la ruta es: "+rutacarpeta);
        System.out.println("Iniciando la generación del reporte...");
        // Ruta externa donde guardar el archivo PDF
        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";

        // Obtener las actividades desde el servicio
        List<actividad> actividades = aservice.listaractividad();
        
        if (actividades == null || actividades.isEmpty()) {
            throw new RuntimeException("La lista de actividades está vacía o es nula.");
        }

        for(actividad a : actividades){
            System.out.println("Actividades=====>>> : "+a.getCondicion()+" "+a.getFecha_registro());
        }
        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(actividades);

        System.out.println("el datasource es: " + datasource.getData());
        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo", "Reporte de Prueba");

        // Cargar el reporte Jasper
        // InputStream jasperInputStream;
        InputStream rut = getClass().getResourceAsStream(rutaexterna);
        System.out.println("la ruta es: " + rut);

        //******
        System.out.println("*****========*******");
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportepdfprueba/report2.jasper");
        System.out.println("***====");
        if (jasperInputStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo reporte.jasper en el classpath.");
        } else {
            System.out.println("El archivo reportd.jasper se cargó correctamente.");
        }
        System.out.println("***====*******");
        System.out.println("***====*******");
        System.out.println("***====*******");

        try {
            jasperInputStream = new ClassPathResource("/reportepdfprueba/report2.jasper").getInputStream();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar el archivo reporte.jasper: " + e.getMessage(), e);
        }

        System.out.println("estamos aquí ****");

        JasperPrint jasperprint ;

        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }

        System.out.println("jasperpring.getName() : " + jasperprint.getName());
        System.out.println("datasource.getData() : " + datasource.getData());

        // Generar el PDF
        byte[] pdfreporte;
        try {
            
            pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
            System.out.println("pdfreporte: "+Arrays.toString(pdfreporte));
        } catch (JRException e) {
            throw new RuntimeException("Error al exportar el reporte a PDF: " + e.getMessage(), e);
        }

        System.out.println("****??????");
//        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
        // Crear el directorio si no existe
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        // Definir la ruta completa del archivo
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";

        // Guardar el reporte en un archivo
        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            fos.write(pdfreporte);
            fos.flush();
            System.out.println("Reporte guardado exitosamente en: " + filepath);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el archivo PDF: " + e.getMessage(), e);
        }

        System.out.println("Esta en esta clase: " + getClass());
        return "redirect:/";
    }

    
    @GetMapping("/pruebareporteactividades4")
    public String generareportedeactividades(
            actividad ac,
            Model modelo,
            @RequestParam("tarea") String tarea) 
    {

        System.out.println("atributo: "+tarea+"\n y la actividad es: "+ac+"\n la ruta es: "+rutacarpeta);
        System.out.println("Iniciando la generación del reporte...");
        // Ruta externa donde guardar el archivo PDF
        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
        
        List<reporte> report = rservice.listareporte();
        
        

        // Obtener las actividades desde el servicio
        List<actividad> actividades = aservice.listaractividad();
        
        if (actividades == null || actividades.isEmpty()) {
            throw new RuntimeException("La lista de actividades está vacía o es nula.");
        }

        for(reporte a : report ){
            System.out.println("Reportes=====>>> : "+a.getEstado()+" "+a.getTarea()+" "+a.getCodigo());
        }
        
        
        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(report);

        System.out.println("el datasource es: " + datasource.getData());
        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo", "Reporte de Prueba");

        // Cargar el reporte Jasper
        // InputStream jasperInputStream;
        InputStream rut = getClass().getResourceAsStream(rutaexterna);
        System.out.println("la ruta es: " + rut);

        //******
        System.out.println("*****========*******");
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportepdfprueba/report4.jasper");
        System.out.println("***====");
        if (jasperInputStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo reporte.jasper en el classpath.");
        } else {
            System.out.println("El archivo reportd.jasper se cargó correctamente.");
        }
        System.out.println("***====*******");
        System.out.println("***====*******");
        System.out.println("***====*******");

        try {
            jasperInputStream = new ClassPathResource("/reportepdfprueba/report4.jasper").getInputStream();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar el archivo reporte.jasper: " + e.getMessage(), e);
        }

        System.out.println("estamos aquí ****");

        JasperPrint jasperprint ;

        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }

        System.out.println("jasperpring.getName() : " + jasperprint.getName());
        System.out.println("datasource.getData() : " + datasource.getData());

        // Generar el PDF
        byte[] pdfreporte;
        try {
            
            pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
            System.out.println("pdfreporte: "+Arrays.toString(pdfreporte));
        } catch (JRException e) {
            throw new RuntimeException("Error al exportar el reporte a PDF: " + e.getMessage(), e);
        }

        System.out.println("****??????");
//        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
        // Crear el directorio si no existe
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        // Definir la ruta completa del archivo
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";

        // Guardar el reporte en un archivo
        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            fos.write(pdfreporte);
            fos.flush();
            System.out.println("Reporte guardado exitosamente en: " + filepath);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el archivo PDF: " + e.getMessage(), e);
        }

        System.out.println("Esta en esta clase: " + getClass());
        return "redirect:/";
    }

    public byte[] generareporte(String reportname) throws JRException {
        InputStream jasperinput = this.getClass().getResourceAsStream("/report1.jasper");
        Map<String, Object> params = null;
        JasperPrint jasperprint = JasperFillManager.fillReport(jasperinput, params, new JREmptyDataSource());
        return JasperExportManager.exportReportToPdf(jasperprint);
    }

}
