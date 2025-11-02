package gmao.clinica.web;

import gmao.clinica.domain.actividad;
import gmao.clinica.service.actividadservice;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.reporteservicio;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author miguelarcadioarangoluna
 */
@RestController
@Slf4j
public class ControladoReporter {

    @Autowired
    private reporteservicio reportservice;

    @Autowired
    private equiposervice eservice;

    @Autowired
    private actividadservice aservice;

    @GetMapping("/generareportes")
    public ResponseEntity<byte[]> GenerarReporte(@RequestParam Map<String, Object> parametro) throws Exception {
        System.out.println("el valor enviado por el get es: ");
        parametro.put("valor1", 12402047);
        parametro.put("valor2", "luna");
        parametro.put("valor3", "arcadio");
        parametro.put("valor4", "arango");
        parametro.put("valor5", "miguel");
        System.out.println("el parametro es: " + parametro);
        var e = eservice.listarequipo();

//      JasperPrint jasperprint = reportservice.generareporte("reportes/ReporteClinica.jasper", parametro);
        JasperPrint jasperprint = reportservice.generareporte("report1.jrxml", parametro);
        byte[] pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", "reporte.pdf");
        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfreporte);
    }

//    @GetMapping("/generareporteprueba")
//    public ResponseEntity<String> GenerarReporte1() throws Exception {
////        public ResponseEntity<byte[]> GenerarReporte1() throws Exception {
//        System.out.println("el valor enviado por el get es: ");
//
////        List<equipo> equipos = eservice.listarequipo();
//        List<actividad> actividades = aservice.listaractividad();
//        System.out.println("Actividades para el reporte son:\n " + actividades);
//        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(actividades);
//        Map<String, Object> parametros = new HashMap<>();
//
//        InputStream jasperInputStream = new ClassPathResource("report1.jasper").getInputStream();
//        JasperPrint jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
//        byte[] pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
//
//        String rutaexterna = "//Users//miguelarcadioarangoluna//Documents/upload/CARPETA";
//        File directorio = new File(rutaexterna);
//
//        if (directorio.exists()) {
//            directorio.mkdirs();
//        }
//        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";
//
//        try ( FileOutputStream fos = new FileOutputStream(directorio)) {
//            fos.write(pdfreporte);
//            System.out.println("Reporte guardado exitosamente!!! en: "+filepath);
//        }catch(IOException e){
//            System.out.println("error: "+e.getMessage());
//            throw new RuntimeException("Error al guardar el archivo PDF."+e);
//        }
//        return ResponseEntity.ok("Reporte generado y guardado en: " + filepath);
////        HttpHeaders headers = new HttpHeaders();
////        headers.setContentType(MediaType.APPLICATION_PDF);
////        headers.setContentDispositionFormData("filename", "reporte.pdf");
////        
////        return ResponseEntity.ok()
////                .headers(headers)
////                .body(pdfreporte);
////        
//    } 
//    @GetMapping("/generareporteprueba")
//    public ResponseEntity<String> GenerarReporte1() throws Exception {
//        System.out.println("El valor enviado por el GET es: ");
//
//        // Obtener las actividades desde el servicio
//        List<actividad> actividades = aservice.listaractividad();
//
//        // Validar que haya datos para generar el reporte
//        if (actividades == null || actividades.isEmpty()) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No hay actividades disponibles para generar el reporte.");
//        }
//
//        // Crear la fuente de datos para el reporte
//        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(actividades);
//
//        // Parámetros del reporte
//        Map<String, Object> parametros = new HashMap<>();
//        parametros.put("Titulo", "Reporte de Actividades"); // Ejemplo de parámetro
//
//        // Cargar el reporte Jasper
//        InputStream jasperInputStream = new ClassPathResource("report1.jasper").getInputStream();
//        JasperPrint jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
//
//        // Generar el PDF
//        byte[] pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
//
//        // Ruta externa donde guardar el archivo PDF
//        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
//
//        // Crear el directorio si no existe
//        File directorio = new File(rutaexterna);
//        if (!directorio.exists()) {
//            directorio.mkdirs();
//        }
//
//        // Ruta del archivo PDF
//        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";
//
//        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
//            fos.write(pdfreporte);
//            fos.flush();
//            System.out.println("Reporte guardado exitosamente en: " + filepath);
//        } catch (IOException e) {
//            System.out.println("Error al guardar el archivo: " + e.getMessage());
//            throw new RuntimeException("Error al guardar el archivo PDF.", e);
//        }
//
//        return ResponseEntity.ok("Reporte generado y guardado en: " + filepath);
//    }
//    @GetMapping("/generareporteprueba")
//    public ResponseEntity<String> GenerarReporte1() throws Exception {
//        System.out.println("El valor enviado por el GET es: ");
//
//        // Obtener las actividades desde el servicio
//        List<actividad> actividades = aservice.listaractividad();
//
////        List<equipo> equipos = eservice.listarequipo();
////        System.out.println("Actividades para el reporte son: " + equipos); //aqui
//        // Crear la fuente de datos para el reporte
//        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(actividades); // aqui
//        Map<String, Object> parametros = new HashMap<>();
//
//        // Cargar el reporte Jasper
//        InputStream jasperInputStream = new ClassPathResource("reporte.jasper").getInputStream();
//        System.out.println("jasperInputStream " + jasperInputStream);
//        JasperPrint jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
//
//        
//        
//        System.out.println("imprime: "+jasperInputStream.getClass());
////        JasperCompileManager.compileReportToFile("path/to/report1.jrxml", "path/to/report1.jasper");
//        // Generar el PDF
//        byte[] pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
//
//        // Ruta externa donde guardar el archivo PDF
//        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";  // Nota: Evita usar doble barra (//)
//
//        // Crear el directorio si no existe
//        File directorio = new File(rutaexterna);
//        if (!directorio.exists()) {
//            directorio.mkdirs(); // Crea el directorio si no existe
//        }
//
//        // Definir la ruta completa del archivo, incluyendo el nombre del archivo
//        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";
//
//        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
//            // Guardar el reporte PDF en el archivo
//            fos.write(pdfreporte);
//            fos.flush();  // Asegúrate de que los datos se escriban correctamente
//            System.out.println("Reporte guardado exitosamente en: " + filepath);
//        } catch (IOException e) {
//            System.out.println("Error al guardar el archivo: " + e.getMessage());
//            throw new RuntimeException("Error al guardar el archivo PDF.", e);
//        }
//
//        // Retornar la respuesta al cliente
//        return ResponseEntity.ok("Reporte generado y guardado en: " + filepath);
//    }



    @GetMapping("/generareporteprueba")
    public ResponseEntity<String> GenerarReporte1() throws Exception {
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
        InputStream jasperInputStream = getClass().getResourceAsStream("/report1.jasper");
        if (jasperInputStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo report1.jasper en el classpath.");
        } else {
            System.out.println("El archivo report1.jasper se cargó correctamente.");
        }

        try {
            jasperInputStream = new ClassPathResource("report1.jasper").getInputStream();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar el archivo report1.jasper: " + e.getMessage(), e);
        }
        System.out.println("Ruta completa del archivo: " + new ClassPathResource("/report4.jasper").getPath());

        System.out.println("estamos aquí ****");

        URL fileUrl = getClass().getResource("/report1.jasper");
        if (fileUrl == null) {
            throw new RuntimeException("El archivo report1.jasper no se encuentra en el classpath.");
        }

        System.out.println("Ruta del archivo report1.jasper: " + fileUrl.getPath());

        File jasperFile = new File(getClass().getClassLoader().getResource("report1.jasper").getFile());
        if (!jasperFile.exists()) {
            throw new RuntimeException("El archivo report1.jasper no se encuentra en el classpath.");
        }
        System.out.println("Ruta del archivo Jasper: " + jasperFile.getAbsolutePath());

        // Llenar el reporte
        JasperPrint jasperprint;

        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            throw new RuntimeException("Error al llenar el reporte: **** " + e.getMessage(), e);
        }

        System.out.println("jasperpring.getName() : " + jasperprint.getName());
        System.out.println("datasource.getData() : " + datasource.getData());

        // Generar el PDF
        byte[] pdfreporte;
        try {
            pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
            System.out.println("***?????????????");
        } catch (JRException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al exportar el reporte a PDF: " + e.getMessage(), e);
        }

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

        // Retornar la respuesta
        return ResponseEntity.ok("Reporte generado y guardado en: " + filepath);
    }

    @GetMapping("/reporteprueba")
    public String reportetext() {
        return "redirect:/";
    }
}
