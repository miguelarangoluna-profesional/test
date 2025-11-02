/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author miguelarcadioarangoluna
 */
public class fechas {
    public void convertirfecha(String fechai, String fechaf) throws ParseException{
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy",Locale.ENGLISH);
        Date fechainicial = sdf.parse(fechai);
        Date fechafin = sdf.parse(fechaf);
        long diferencia = fechafin.getTime() - fechainicial.getTime();
        System.out.println("la diferencia de fecha es: "+diferencia);
        TimeUnit tiempo = TimeUnit.DAYS;
        long diferencia1 = tiempo.convert(diferencia, TimeUnit.MILLISECONDS);
        System.out.println("el tiempo es: "+diferencia1);
    }
    
    
    
    /*
    SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.ENGLISH);
        Date firstDate = sdf.parse("06/15/2023");
        Date secondDate = sdf.parse("02/28/2030");
        long diff = secondDate.getTime() - firstDate.getTime();
        TimeUnit time = TimeUnit.DAYS; 
        long diffrence = time.convert(diff, TimeUnit.MILLISECONDS);
        System.out.println("The diferencia en días es: "+diffrence);
        
        Date hoy = new Date();
        System.out.println("la fecha de hoy es: "+hoy);
        String fecha = sdf.format(hoy);
        System.out.println("la fecha en formato es: "+fecha);
        
    */
}
