/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.test;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public class desfragmentarmensaje {
    
    public void descomponermensaje(String mensaje){
        System.out.println("El mensaje recibido es\n"+mensaje);
        List<String> li = new ArrayList<>();
        String des =  mensaje;
        String [] desve = des.split("\\,");
        System.out.println("El tamaño del mensaje: "+desve.length);
        String x = desve[1];
        int tamano = desve.length;
        String[] vector =  new String[tamano];
        System.out.println("X es: "+x);
        for(int i=0;i<tamano;i++){
            vector[i]=desve[i].toString();
                    
        }
        for(String n: vector){
            System.out.println("vector=======>>>> "+n);
        }
        System.out.println("el vector es: "+vector);
    }
}
