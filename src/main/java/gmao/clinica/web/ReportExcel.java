/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.service.mantenimientopreventivoservice;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.Year;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class ReportExcel {

    @Autowired
    private mantenimientopreventivoservice mantoservice;

    @GetMapping("/reportesExcel")
    @ResponseBody
    public String reportExcel() {
        return "redirect:/";
    }

    public void generareportedeactividadesmantenimientopreventivoexcel(int codigomantenimientopreventivo) {
        log.info("INICIANDO EL REPORTE EN EXCEL");

        // Ruta externa donde guardar el archivo Excel
        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
        List<Object[]> mante = mantoservice.findmantenimientopreventivo(codigomantenimientopreventivo,"01-02-2025");
        List<Map<String, String>> manto = new ArrayList<>();

        // Preparar los datos para el reporte
        for (Object[] o : mante) {
            Map<String, String> m = new HashMap<>();
            m.put("nombrepersona", (String) o[0]);
            m.put("tarea", (String) o[1]);
            m.put("fecha", (String) o[2]);
            m.put("cargo", (String) o[3]);
            m.put("estado", (String) o[4]);
            manto.add(m);
        }

        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(manto);

        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo", "Reporte de Mantenimiento");
        Date fechaactual = new Date();
        parametros.put("fecha", fechaactual);
        String mesprueba = convertirfechalocaldatetimeastring();
        parametros.put("fechahoraminutosegundo", mesprueba);

        // Cargar el reporte Jasper
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportepdfprueba/report5_4.jasper");
        JasperPrint jasperprint;
        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }

        // Exportar el reporte a Excel
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".xlsx";

        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperprint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(fos));

            // Configuración opcional del exportador
            SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
            config.setOnePagePerSheet(false);  // Todos los datos en una sola hoja
            config.setDetectCellType(true);   // Detectar el tipo de celda automáticamente
            config.setCollapseRowSpan(false); // No colapsar filas combinadas
            exporter.setConfiguration(config);

            exporter.exportReport();
            log.info("Reporte Excel guardado exitosamente en: " + filepath);
        } catch (JRException | IOException e) {
            throw new RuntimeException("Error al exportar el reporte a Excel: " + e.getMessage(), e);
        }
    }

    public String convertirfechalocaldatetimeastring() {
        LocalDateTime fecha = LocalDateTime.now();
        Month mes = Month.of(fecha.getMonthValue());
        Year ano = Year.of(fecha.getYear());
        int dia = fecha.getDayOfMonth();
        int hora = fecha.getHour();
        int minuto = fecha.getMinute();
        String conversionmesString = mes.name();
        String conversionanoString = ano.toString();
        String conversiondiaString = String.valueOf(dia);
        String conversionhora = String.valueOf(hora);
        String conversionminuto = String.valueOf(minuto);
        String mescompleto = conversionanoString
                + " " + conversionmesString
                + " " + conversiondiaString
                + " " + conversionhora
                + " " + conversionminuto;
        System.out.println("mes completo: " + mescompleto);
        return mescompleto;
    }

}
