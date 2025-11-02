/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.test;

import gmao.clinica.clasespruebas.mesescondias;
import gmao.clinica.metodos.periodofrecuencia;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class CalcularCalendarioFechasConLocalDate {
    
    public List<LocalDate> VectorFechasLocalDate(int periodo, int mes) {
        LocalDate gf = LocalDate.now();
        Month nombremes = Month.of(mes);
//        System.out.println("mes recibido "+nombremes);
        LocalDate fg = LocalDate.of(gf.getYear(), nombremes, 1);
        int r = 12 / periodo;
//        System.out.println("periodos a guardar: " + r);
        LocalDate[] vectorfechas = new LocalDate[12 / periodo];
        List<LocalDate> programacionfechas = new ArrayList<>();
        for (int i = 0; i < r; i++) {
            if (i == 0) {
                vectorfechas[i] = fg;
                programacionfechas.add(fg);
            } else {
                fg = vectorfechas[i - 1];
                vectorfechas[i] = fg.plusMonths(periodo);
                programacionfechas.add(vectorfechas[i]);
            }
        }
        return programacionfechas;
    }
    
    
    public int HallarPeriodicidadRecibiendoString(String perfre) {
        int valor=0;
        String frecuencia = perfre;
        if (null == frecuencia) {
            return valor;
        } else return switch (frecuencia) {
            case "ANUAL" -> valor= periodofrecuencia.ANUAL.getCantidad();
            case "SEMESTRAL" -> valor= periodofrecuencia.SEMESTRAL.getCantidad();
            case "CUATRIMESTRAL" -> valor= periodofrecuencia.CUATRIMESTRAL.getCantidad();
            case "TRIMESTRAL" -> valor= periodofrecuencia.TRIMESTRAL.getCantidad();
            case "BIMESTRAL" -> valor= periodofrecuencia.BIMESTRAL.getCantidad();
            case "MENSUAL" -> valor= periodofrecuencia.MENSUAL.getCantidad();
            default -> valor;
        };
        
    }

    public int HallarMesRecibienString(String mes) {
        String selemes = mes;
        int numeromes= 0;
        if (null == selemes) {
            return numeromes;
        } else return switch (selemes) {
            case "ENERO" -> numeromes = mesescondias.ENERO.getMes();
            case "FEBRERO" -> numeromes = mesescondias.FEBRERO.getMes();
            case "MARZO" -> numeromes = mesescondias.MARZO.getMes();
            case "ABRIL" -> numeromes = mesescondias.ABRIL.getMes();
            case "MAYO" -> numeromes = mesescondias.MAYO.getMes();
            case "JUNIO" -> numeromes = mesescondias.JUNIO.getMes();
            case "JULIO" -> numeromes = mesescondias.JULIO.getMes();
            case "AGOSTO" -> numeromes = mesescondias.AGOSTO.getMes();
            case "SEPTIEMBRE" -> numeromes = mesescondias.SEPTIEMBRE.getMes();
            case "OCTUBRE" -> numeromes = mesescondias.OCTUBRE.getMes();
            case "NOVIEMBRE" -> numeromes = mesescondias.NOVIEMBRE.getMes();
            case "DICIEMBRE" -> numeromes = mesescondias.DICIEMBRE.getMes();
            default -> numeromes;
        };
    }
    
}
