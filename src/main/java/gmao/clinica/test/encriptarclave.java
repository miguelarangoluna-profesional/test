/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.test;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 *
 * @author miguelarcadioarangoluna
 */

public class encriptarclave {
    
    public static void main(String[] args) {
        var clave= "abcd";
        System.out.println("la clave actual es: "+clave);
        System.out.println("la clave generada es: "+encriptarpassword(clave));
    }
    
    public static String encriptarpassword(String clave){
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(clave);
    }
        
}
