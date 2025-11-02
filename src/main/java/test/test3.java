/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import gmao.clinica.notificaciones.notificacionesinternas;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author miguelarcadioarangoluna
 */
public class test3 {
    
    
    public static void main(String[] args) {
        System.out.println("Prueba con localdate y localdatetime");
        LocalDate fechahoy = LocalDate.now();
        LocalDateTime ldt = LocalDateTime.now();
        LocalDate ld1 = LocalDate.of(2024, 12,15);
        System.out.println("La fecha de hoy es:\n "+fechahoy);
        System.out.println("El día de hoy es:\n "+ldt.getDayOfMonth());
        String fecha = "2023-11-18";
        diferenciafechaslocaldate(fecha);
        diferenciafechaslocaldate(2023,11,27);
    }
    
    public static void diferenciafechaslocaldate(String fecha){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate hoy= LocalDate.now();
        
        LocalDate fecharecibida = LocalDate.parse(fecha, formato);
        LocalDate asignarfecha = LocalDate.of(2024,12, 14);
        System.out.println("la fecha asignada es: "+asignarfecha);
        long diferencia = ChronoUnit.DAYS.between(fecharecibida, hoy);
        System.out.println("La diferencia de fecha es: "+diferencia);
    }
    
    public static void diferenciafechaslocaldate(int ano, int mes, int dia){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate hoy= LocalDate.now();
        LocalDate asignarfecha = LocalDate.of(ano,mes, dia);
        long diferencia = ChronoUnit.DAYS.between(asignarfecha, hoy);
        System.out.println("La difencia en dia es: "+diferencia);
        diferencia = ChronoUnit.MONTHS.between(asignarfecha, hoy);
        System.out.println("La difencia en mes es: "+diferencia);
        diferencia = ChronoUnit.YEARS.between(asignarfecha, hoy);
        System.out.println("La difencia en año: "+diferencia);
        System.out.println("la fecha asignada es: "+asignarfecha);
    }
    
    
    
}
