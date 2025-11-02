/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.mail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class correo {
    
    @Autowired
    private JavaMailSender enviodecorreo;
    
    
    public void enviarcorreo(String[] para, String sujeto, String texto){
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(para);
        mensaje.setSubject(sujeto);
        mensaje.setText(texto);
        mensaje.setFrom("miguel.arango@tpdindustrial.co");
        enviodecorreo.send(mensaje);
    }
}
