/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.notificaciones;

import java.time.LocalDate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Component
public class ProgramarNotificacion {
   
    
    
    
    @Scheduled(cron = "0 */20 * * * *")
    public void testprogramarnoticiaciones(){
         LocalDate fecha = LocalDate.now();
         System.out.println("Esta es una notificacion para imprimir la fecha provenientes desde la clase ProgramarNotificacion: "+fecha);
    }
}
