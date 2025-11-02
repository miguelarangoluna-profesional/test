package gmao.clinica.notificaciones;

import java.util.concurrent.TimeUnit;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 *
 * @author miguelarcadioarangoluna
 */

public class notificacion {
    
//    @Scheduled(fixedDelay = 10,timeUnit = TimeUnit.MINUTES)
    public void notificacionperiodica(){
        
        System.out.println("Este es un mensaje de manera periodica proveniente de la clase notificacion");
    }
    
}
