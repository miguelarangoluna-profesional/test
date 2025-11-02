package gmao.clinica.test;

import gmao.clinica.clasespruebas.mesescondias;
import org.springframework.beans.factory.annotation.Autowired;
import gmao.clinica.metodos.periodofrecuencia;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class test3 {

    public static void main(String[] args) {
        ProgramarFechaCronograma pf = new ProgramarFechaCronograma();
        List<LocalDate> listafecha = VectorFechasLocalDate(2,1);
        LocalDate hoy = LocalDate.now();
        List<LocalDate> prueba = new ArrayList<>();
        for(LocalDate f:listafecha){
            //pasar los parametros para el dia a recordar y el mes
            prueba.add(fecharecordar(15,f));
        }
        System.out.println("prueba "+prueba);
    }
    
    
    public static LocalDate fecharecordar(int remember,LocalDate fechalista){
        Month m = Month.of(fechalista.getMonthValue());
        m = m.minus(1);
        YearMonth diadelmes = YearMonth.of(fechalista.getYear(), m);
        LocalDate fecha = LocalDate.of(fechalista.getYear(),m,diadelmes.lengthOfMonth()-remember);
        return fecha;
    }
    
    
    

/*
    Este metodo recibe como parametros la periodicidad el cual puede
    mensual, bimestral,semestral,anual,cuatrimestral, trimestral tipo entero
    y tambien recibe el numero del mes en tipo entero. 
    El resultado es una lista de las fechas que le corresponde.
*/
    public static List<LocalDate> VectorFechasLocalDate(int periodo, int mes) {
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

    /*
    Este metdo recibe en tipo de letra la periodicidad del cual puedes ser
    BIMESTRAL, SEMESTRAL, CUATRIMESTRAL, TRIMESTRAL, ANUAL,MENSUAL. 
    El retorno de este es la cantidad en numero que le representa.   
    */
    public static int HallarPeriodicidadRecibiendoString(String perfre) {
        int valor = 0;
        String frecuencia = perfre;
        if (null == frecuencia) {
            return valor;
        } else {
            return switch (frecuencia) {
                case "ANUAL" ->
                    valor = periodofrecuencia.ANUAL.getCantidad();
                case "SEMESTRAL" ->
                    valor = periodofrecuencia.SEMESTRAL.getCantidad();
                case "CUATRIMESTRAL" ->
                    valor = periodofrecuencia.CUATRIMESTRAL.getCantidad();
                case "TRIMESTRAL" ->
                    valor = periodofrecuencia.TRIMESTRAL.getCantidad();
                case "BIMESTRAL" ->
                    valor = periodofrecuencia.BIMESTRAL.getCantidad();
                case "MENSUAL" ->
                    valor = periodofrecuencia.MENSUAL.getCantidad();
                default ->
                    valor;
            };
        }

    }

    
     /*
    Este metdo recibe en tipo de letra el mes desde:
    ENERO hasta DICIEMBRE.
    De la misma manera, retorna un tipo entero.
    */
    public int HallarMesRecibienString(String mes) {
        String selemes = mes;
        int numeromes = 0;
        if (null == selemes) {
            return numeromes;
        } else {
            return switch (selemes) {
                case "ENERO" ->
                    numeromes = mesescondias.ENERO.getMes();
                case "FEBRERO" ->
                    numeromes = mesescondias.FEBRERO.getMes();
                case "MARZO" ->
                    numeromes = mesescondias.MARZO.getMes();
                case "ABRIL" ->
                    numeromes = mesescondias.ABRIL.getMes();
                case "MAYO" ->
                    numeromes = mesescondias.MAYO.getMes();
                case "JUNIO" ->
                    numeromes = mesescondias.JUNIO.getMes();
                case "JULIO" ->
                    numeromes = mesescondias.JULIO.getMes();
                case "AGOSTO" ->
                    numeromes = mesescondias.AGOSTO.getMes();
                case "SEPTIEMBRE" ->
                    numeromes = mesescondias.SEPTIEMBRE.getMes();
                case "OCTUBRE" ->
                    numeromes = mesescondias.OCTUBRE.getMes();
                case "NOVIEMBRE" ->
                    numeromes = mesescondias.NOVIEMBRE.getMes();
                case "DICIEMBRE" ->
                    numeromes = mesescondias.DICIEMBRE.getMes();
                default ->
                    numeromes;
            };
        }
    }

}
