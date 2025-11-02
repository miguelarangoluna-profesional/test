package test;

import gmao.clinica.clasespruebas.mesescondias;
import gmao.clinica.metodos.periodofrecuencia;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.format.annotation.DateTimeFormat;

public class Calendario {

    public static void main(String[] args) {

        List<LocalDate> listfecha = VectorFechasLocalDate(3, 12);
        String mes;
        System.out.println("lista fecha " + listfecha);
        System.out.println("lista fecha por posicion 0 " + listfecha.get(0).getMonth());
        List<LocalDate> listfecha1 = List.of(
                LocalDate.of(2025, 5, 1),
                LocalDate.of(2025, 8, 1),
                LocalDate.of(2025, 12, 1)
        );
        System.out.println("listfecha1 " + listfecha1);

        LocalDate mes1 = LocalDate.of(2025, 4, 20);
        List<Object> ob = new ArrayList<>();
        LocalDate meshoy = LocalDate.now();
        System.out.println("mes hoy "+meshoy);
        System.out.println("listfecha "+listfecha);
        //Calcular tamaño del vector de la consulta listfecha.
        int tamano = listfecha.size();
        System.out.println("Tamaño "+tamano);
        for (int i = 0; i < listfecha.size(); i++) {
            if (meshoy.getMonthValue() <= listfecha.get(i).getMonthValue()) {
                tamano = i;
                System.out.println("mes seleccionado "+meshoy.getMonth()+" en la posicion "+i);
                break;
            } else {
            }
        }
        
        System.out.println("Posicion ==> "+tamano);
        
        for (LocalDate f : listfecha) {
            Map<String, Object> ma = new HashMap<>();
            mes = f.getMonth() + " - " + f.getMonthValue();
            ma.put("Fechas", (Integer) f.getMonthValue());
            ma.put("calculo", consultarfecha(f.getMonthValue(), 3));
            ma.put("Fechas mes", mes);
            System.out.println("ma " + ma);
            ob.add(ma);
        }
    }

    /*
    
    */
    public static String consultarfecha(int mesperiodo, int recordar) {
        LocalDate fechahoy = LocalDate.now();
        LocalDate fechaprogramada = LocalDate.of(2025, 2, 3);
        int year = fechaprogramada.getYear();
        int mes = fechahoy.getMonthValue();
        System.out.println("mes " + mes);
        int resultado = mesperiodo - mes;
        System.out.println("periodo " + mesperiodo);
        System.out.println("diferecia " + resultado);
        YearMonth yearmonth = YearMonth.of(fechahoy.getYear(), fechahoy.getMonthValue());
        int dias = yearmonth.lengthOfMonth();
        System.out.println("dias " + dias);
        if (resultado == 1) {
            resultado = dias - recordar;
            return (resultado <= 0) ? " Debe hacer el mantenimiento preventivo " : " No tiene mantenimiento preventivo vigente ";
        } else {
            return "No hay actividad pendiente";
        }
    }

    public static void calcularmes() {
        LocalDate fechainicio = LocalDate.now();
        LocalDate fechafin = LocalDate.of(2025, 2, 28);
        LocalDate fechaprueba = LocalDate.of(2025, 1, 13);
        System.out.println("fechainicio " + fechainicio);
        System.out.println("fechafin " + fechafin);
        Period p = fechainicio.until(fechafin);

        long Difeyear = ChronoUnit.YEARS.between(fechaprueba, fechafin);
        long Difemes = ChronoUnit.MONTHS.between(fechaprueba, fechafin);
        long Difedia = ChronoUnit.DAYS.between(fechaprueba, fechafin);
        System.out.println("Diferencia año " + Difeyear);
        System.out.println("Diferencia mes " + Difemes);
        System.out.println("Diferencia dia " + Difedia);
    }

    public static List<LocalDate> VectorFechasLocalDate(int periodo, int mes) {
        LocalDate gf = LocalDate.now();
        Month nombremes = Month.of(mes);
        LocalDate fg = LocalDate.of(gf.getYear(), nombremes, 1);
        int r = 12 / periodo;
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

    public static int HallarMesRecibienString(String mes) {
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

    public static String calcularmes(int numeromes, Month textomes) {
        System.out.println("month " + textomes);
        Month febrero = Month.FEBRUARY;
        LocalDate fechahoy = LocalDate.now();
        System.out.println("fecha hoy " + fechahoy);
        LocalDate fechafin = LocalDate.of(2025, 2, 12);
        System.out.println("fecha programada " + fechafin);
        Period periodo = fechahoy.until(fechafin);

        long diferenciadias = ChronoUnit.DAYS.between(fechafin, fechahoy);
        long diferenciames = ChronoUnit.MONTHS.between(fechahoy, fechafin);
        long diferenciayear = ChronoUnit.YEARS.between(fechafin, fechahoy);
        System.out.println("*****DIAS " + diferenciadias);
        System.out.println("*****MES " + diferenciames);
        System.out.println("*****AÑO " + diferenciayear);
        System.out.println("perido chronology \n"
                + periodo.getChronology() + " - "
                + +periodo.getDays() + " - "
                + +periodo.toTotalMonths());
        System.out.println("DIFERENCIA ES: ---->>>\n"
                + "anó -> " + periodo.getYears() + "\n"
                + "mes -> " + periodo.getMonths() + "\n"
                + "día -> " + periodo.getDays());
        LocalDate f = LocalDate.now();
        System.out.println("Fecha f: " + f);
        LocalDate fe = LocalDate.of(2025, 4, 24);

        f = f.minusMonths(numeromes);
        System.out.println("El mes de " + f.getMonth() + " tiene " + f.lengthOfMonth() + " días");
        System.out.println("fecha f: " + f + " - " + fe);
//        return f.getMonth().name();
        return textomes.name();
    }

}
