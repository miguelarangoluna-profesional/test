package gmao.clinica.test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class fechaslocaldate {
    
    public void fechatipolocaldate(){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fechaestablecidad = LocalDate.parse("2023-12-14", dtf);
        LocalDate fecha = LocalDate.now();
        System.out.println("la fecha establecidad es: "+fechaestablecidad);
        long diferenciadias = ChronoUnit.DAYS.between(fechaestablecidad, fecha);
        long mes = ChronoUnit.MONTHS.between(fechaestablecidad, fecha);
        System.out.println("la diferencia en meses es: "+mes);
        System.out.println("la diferencia en días es: "+diferenciadias);
        System.out.println("estamos en la clase fechaslocaldate en el metodo fechatipolocaldate");
        System.out.println("la fecha es: "+fecha);
    }
    
}
