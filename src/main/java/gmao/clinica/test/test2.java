package gmao.clinica.test;

import gmao.clinica.clasespruebas.mesescondias;
import gmao.clinica.metodos.periodofrecuencia;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class test2 {

    public static void
         main(String[] args) {
        int seleccionmes = 11;
        int periodo = periodofrecuencia.CUATRIMESTRAL.getCantidad();
        int mee = 12;
        LocalDate hoy = LocalDate.now();
//        EstablecerMesMantenimiento(periodo,seleccionmes,hoy);
        String frecuencia = HallarPeriodicidad(periodo);
        String m = HallarMesConElNumero(seleccionmes);
        if (seleccionmes <= 0 || seleccionmes > 12) {
            System.out.println("El mes digitado no corresponde");
        } else {
            List<LocalDate> fechas = new ArrayList<>();
            fechas = guardarfrecuencia(periodo, seleccionmes);
            fechas.get(1);
            LocalDate hy = LocalDate.now();
            System.out.println("Le fecha de hoy es: "+hy);
            for(int i=0;i<fechas.size();i++){
                if(hy.isBefore(fechas.get(i))){
                    System.out.println("Hay tiempo ");
                }else{
                    System.out.println("Ups, ... !Ha vencido!! ");
                }
                System.out.println("Impresion dentro del metodo f: "+fechas.get(i));
            }
            System.out.println("fecha posición 1 "+fechas.get(1));
            System.out.println("lista LocalDate fechas: "+fechas);
        }
    }

    public static List<LocalDate> guardarfrecuencia(int periodo, int mes) {
        LocalDate gf = LocalDate.now();
        Month nombremes = Month.of(mes);
        System.out.println("mes recibido "+nombremes);
        LocalDate fg = LocalDate.of(gf.getYear(), nombremes, 1);
        int r = 12 / periodo;
        System.out.println("periodos a guardar: " + r);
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
    
    
    
    public static void guardarfrecuencia2(int periodo, int mes) {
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
        LocalDate textfecha = programacionfechas.get(0);
        Month mostrar = textfecha.getMonth();
        int y = textfecha.getYear();
    }
    
    
    public static void EstablecerMesMantenimiento(int periodo, int mes, LocalDate fecha) {
        Year a = Year.now();
        String m = Month.of(mes).toString();
        System.out.println("m " + m);
        Month month3 = Month.valueOf(m);
        System.out.println("month3: " + month3);
        int numeromes = month3.getValue();
        System.out.println("numeromes " + numeromes);
        System.out.println("El año es: " + a);
        Month month1 = Month.of(mes);
        Month month2 = month1;
        System.out.println("month1 " + month1);
        LocalDate fecha2 = LocalDate.of(a.getValue(), month2, mes);
        System.out.println("fecha2: " + fecha2);
        fecha2 = fecha2.plusMonths(periodo);
        System.out.println("fecha2+periodo: " + fecha2);
    }

    public static void guardarfrecuencia1(int periodo, int mes) {
        LocalDate gf = LocalDate.now();

        Month nombremes = Month.of(mes);
        System.out.println("mes recibido "+nombremes);
        LocalDate fg = LocalDate.of(gf.getYear(), nombremes, 1);
        System.out.println("La fecha es: " + fg);
        System.out.println("El mes es: " + nombremes);
        System.out.println("El año es: " + gf.getYear());
        int r = 12 / periodo;
        System.out.println("periodos a guardar: " + r);
        LocalDate[] vectorfechas = new LocalDate[12 / periodo];
        List<LocalDate> programacionfechas = new ArrayList<>();
        for (int i = 0; i < r; i++) {
            if (i == 0) {
                vectorfechas[i] = fg;
                programacionfechas.add(fg);
//                System.out.println("vector fecha codicion i " + vectorfechas[i]);
//                System.out.println("Fechas registrada " + programacionfechas);
            } else {
                fg = vectorfechas[i - 1];
                vectorfechas[i] = fg.plusMonths(periodo);
                programacionfechas.add(vectorfechas[i]);
//                System.out.println("vector fecha codicion i-1" + vectorfechas[i]);
//                System.out.println("Fechas registrada " + programacionfechas);
            }
        }
        System.out.println("fechas registrada "+programacionfechas);
//        Month m = Month.of(mes);
//        Year anos = Year.now();
//        System.out.println("mes: " + m);
//        m = m.plus(mes);
//        System.out.println("m: " + m);
//        LocalDate f1 = LocalDate.of(anos.getValue(), m.getValue(), 12);
//        System.out.println("La fecha " + f1);
    }

    public static String HallarPeriodicidad(int valor) {
        String frecuencia = "No hay selección";
        if (valor <= 0 || valor == 5 || valor > 6) {
            frecuencia = "no corresponde a ninguna periodicidad";
        } else {
            if (valor == periodofrecuencia.ANUAL.getCantidad()) {
                return frecuencia = periodofrecuencia.ANUAL.name();
            } else if (valor == periodofrecuencia.SEMESTRAL.getCantidad()) {
                return frecuencia = periodofrecuencia.SEMESTRAL.name();
            } else if (valor == periodofrecuencia.CUATRIMESTRAL.getCantidad()) {
                return frecuencia = periodofrecuencia.CUATRIMESTRAL.name();
            } else if (valor == periodofrecuencia.TRIMESTRAL.getCantidad()) {
                return frecuencia = periodofrecuencia.TRIMESTRAL.name();
            } else if (valor == periodofrecuencia.BIMESTRAL.getCantidad()) {
                return frecuencia = periodofrecuencia.BIMESTRAL.name();
            } else if (valor == periodofrecuencia.MENSUAL.getCantidad()) {
                return frecuencia = periodofrecuencia.MENSUAL.name();
            } else {
                return "no hay nada";
            }
        }
        return frecuencia;
    }

    public static String HallarMesConElNumero(int mes) {
        String selemes = null;
        if (mesescondias.ENERO.getMes() == mes) {
            return selemes = mesescondias.ENERO.name();
        } else if (mesescondias.FEBRERO.getMes() == mes) {
            return selemes = mesescondias.FEBRERO.name();
        } else if (mesescondias.MARZO.getMes() == mes) {
            return selemes = mesescondias.MARZO.name();
        } else if (mesescondias.ABRIL.getMes() == mes) {
            return selemes = mesescondias.ABRIL.name();
        } else if (mesescondias.MAYO.getMes() == mes) {
            return selemes = mesescondias.MAYO.name();
        } else if (mesescondias.JUNIO.getMes() == mes) {
            return selemes = mesescondias.JUNIO.name();
        } else if (mesescondias.JULIO.getMes() == mes) {
            return selemes = mesescondias.JULIO.name();
        } else if (mesescondias.AGOSTO.getMes() == mes) {
            return selemes = mesescondias.AGOSTO.name();
        } else if (mesescondias.SEPTIEMBRE.getMes() == mes) {
            return selemes = mesescondias.SEPTIEMBRE.name();
        } else if (mesescondias.OCTUBRE.getMes() == mes) {
            return selemes = mesescondias.OCTUBRE.name();
        } else if (mesescondias.NOVIEMBRE.getMes() == mes) {
            return selemes = mesescondias.NOVIEMBRE.name();
        } else if (mesescondias.DICIEMBRE.getMes() == mes) {
            return selemes = mesescondias.DICIEMBRE.name();
        } else {
            return "No corresponde";
        }
    }

    public static void EstablecerMesMantenimiento1(int periodo, int mes) {
        String nombredelmes = String.valueOf(Month.of(mes));
        System.out.println("El mes es: " + nombredelmes);
        Month month3 = Month.valueOf(nombredelmes);
        System.out.println("month3: " + month3);
        Year a = Year.now();
        System.out.println("El año es: " + a);
        Month month1 = Month.of(mes);
        Month month2 = month1;
        DayOfWeek diasemana = DayOfWeek.of(7);
        System.out.println("diaseamana " + diasemana);
        System.out.println("month1: " + month1);
        month1 = month1.plus(periodo);
        System.out.println("month1+periodo: " + month1);
        LocalDate fecha2 = LocalDate.of(a.getValue(), month2, mes);
        LocalDate fecha3 = fecha2;
        System.out.println("fecha2: " + fecha2);
        fecha2 = fecha2.plusMonths(periodo);
        System.out.println("fecha2+periodo: " + fecha2);
        fecha3 = fecha3.plusMonths(mes);
        System.out.println("fecha3 " + fecha3);
    }

    public static void EstablecerMesMantenimiento2(int periodo, int mes) {
        Year a = Year.now();
        String m = Month.of(mes).toString();
        System.out.println("m " + m);
        Month month3 = Month.valueOf(m);
        System.out.println("month3: " + month3);
        int numeromes = month3.getValue();
        System.out.println("numeromes " + numeromes);
        System.out.println("El año es: " + a);
        Month month1 = Month.of(mes);
        Month month2 = month1;
        System.out.println("month1 " + month1);
        LocalDate fecha2 = LocalDate.of(a.getValue(), month2, mes);
        System.out.println("fecha2: " + fecha2);
        fecha2 = fecha2.plusMonths(periodo);
        System.out.println("fecha2+periodo: " + fecha2);
    }
}
