/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.test;

import java.util.concurrent.TimeUnit;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Component
public class Calendario {
 
    @Scheduled(fixedDelay = 60000,timeUnit = TimeUnit.SECONDS)
    public void notificacion(){
        System.out.println("Enviando notificaciones");
    }
}
