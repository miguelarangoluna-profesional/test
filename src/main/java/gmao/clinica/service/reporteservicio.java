package gmao.clinica.service;

import gmao.clinica.domain.equipo;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

@Service
public class reporteservicio {

    private static final String RUTA_CARPETA = "//Users//miguelarcadioarangoluna//Documents/upload/";

    @Autowired
    private equiposervice equiservice;
    
    public JasperPrint generareporte(String templatereporte, Map<String, Object> parameters) throws Exception {
        ClassPathResource resource = new ClassPathResource(templatereporte);
        InputStream reportStream = resource.getInputStream();
        JasperReport jasperreport = JasperCompileManager.compileReport(reportStream);
        JasperPrint jasperprint = JasperFillManager.fillReport(jasperreport, parameters, new JREmptyDataSource());
        return jasperprint;
    }

    public String exportpdf(String reporte) throws FileNotFoundException, JRException {
        String path = RUTA_CARPETA;
        List<equipo> e = equiservice.listarequipo();
        File file = ResourceUtils.getFile("classpath:reportesclinica/ReporteClinica.jrxml");
        JasperReport jaspereport = JasperCompileManager.compileReport(file.getAbsolutePath());
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(e);
        Map<String, Object> parameter = new HashMap<>();
        parameter.put("Creado por", "Miguel Arango");
        JasperPrint jasperprint = JasperFillManager.fillReport(jaspereport, parameter,datasource);
        if(reporte.equalsIgnoreCase("html")){
            JasperExportManager.exportReportToHtmlFile(jasperprint,path+"Equipo.html");
        }
        if(reporte.equalsIgnoreCase("pdf")){
            JasperExportManager.exportReportToPdfFile(jasperprint,path+"Equipo.pdf");
        }
        return "Reporte generaro en path: "+path;
    }
}
