package gmao.clinica.test;

import gmao.clinica.service.reporteservice;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import org.springframework.beans.factory.annotation.Autowired;

public class test1 {


    public static void main(String[] args) {
        
        try {
            // Ruta del archivo .jrxml dentro de resources
            String reportPath = "/report2.jrxml";

            // Cargar el archivo .jrxml desde el classpath
            InputStream reportStream = test1.class.getResourceAsStream(reportPath);
            if (reportStream == null) {
                throw new RuntimeException("No se encontró el archivo: " + reportPath);
            }

            // Compilar el archivo .jrxml a JasperReport
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            // Parámetros del reporte
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("ReportTitle", "Reporte de Test1");
            parameters.put("Author", "Usuario GMAO");

            // Usar un datasource vacío
            JRDataSource dataSource = new JREmptyDataSource();

            // Llenar el reporte
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            // Crear el directorio 'output' si no existe
            File outputDir = new File("output");
            if (!outputDir.exists()) {
                outputDir.mkdir();
                System.out.println("Directorio 'output' creado.");
            }

            // Exportar el reporte a un archivo PDF
            String outputPath = "output/test1.pdf";
            JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath);

            System.out.println("Reporte generado exitosamente en: " + outputPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}