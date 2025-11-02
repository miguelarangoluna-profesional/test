/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.test;

import static gmao.clinica.test.test3.VectorFechasLocalDate;
import static gmao.clinica.test.test3.fecharecordar;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Component
public class ProgramarFechaCronograma {

    public LocalDate fecharecordar(int remember, LocalDate fechalista) {
        Month m = Month.of(fechalista.getMonthValue());
        m = m.minus(1);
        YearMonth diadelmes = YearMonth.of(fechalista.getYear(), m);
        LocalDate fecha = LocalDate.of(fechalista.getYear(), m, diadelmes.lengthOfMonth() - remember);
        return fecha;
    }

//    /*
//    Este metodo recibe como parametros la periodicidad el cual puede
//    mensual, bimestral,semestral,anual,cuatrimestral, trimestral tipo entero
//    y tambien recibe el numero del mes en tipo entero. 
//    El resultado es una lista de las fechas que le corresponde.
//     */
//    public List<LocalDate> VectorFechasLocalDate(int periodo, int mes) {
//        LocalDate gf = LocalDate.now();
//        Month nombremes = Month.of(mes);
////        System.out.println("mes recibido "+nombremes);
//        LocalDate fg = LocalDate.of(gf.getYear(), nombremes, 1);
//        int r = 12 / periodo;
////        System.out.println("periodos a guardar: " + r);
//        LocalDate[] vectorfechas = new LocalDate[12 / periodo];
//        List<LocalDate> programacionfechas = new ArrayList<>();
//        for (int i = 0; i < r; i++) {
//            if (i == 0) {
//                vectorfechas[i] = fg;
//                programacionfechas.add(fg);
//            } else {
//                fg = vectorfechas[i - 1];
//                vectorfechas[i] = fg.plusMonths(periodo);
//                programacionfechas.add(vectorfechas[i]);
//            }
//        }
//        return programacionfechas;
//    }

}
