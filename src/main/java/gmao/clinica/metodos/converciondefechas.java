/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.metodos;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author miguelarcadioarangoluna
 */
public class converciondefechas {

    public long convertirfecha(String fechai, String fechaf) throws ParseException{
        SimpleDateFormat sdf = new SimpleDateFormat("DD/MM/yyyy",Locale.ENGLISH);
        Date fechainicial = sdf.parse(fechai);
        Date fechafin = sdf.parse(fechaf);
        long diferencia = fechafin.getTime() - fechainicial.getTime();
        System.out.println("la diferencia de fecha es: "+diferencia);
        TimeUnit tiempo = TimeUnit.DAYS;
        long diferencia1 = tiempo.convert(diferencia, TimeUnit.MILLISECONDS);
        System.out.println("el tiempo es: "+diferencia1);
        return diferencia1;
    }
}
