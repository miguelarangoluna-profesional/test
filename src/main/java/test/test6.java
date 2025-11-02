/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import java.util.Objects;

/**
 *
 * @author miguelarcadioarangoluna
 */
public class test6 {
    public static void main(String[] args) {
        test4 vector = new test4();
        vector.setNombre("miguel");
        vector.setDocumento(12402047);
        vector.setSueldo(1700000);
        System.out.println("vector: "+vector);
        
        Object o = new Object();
        
        Objects.requireNonNull(o, "no debe estar vacio");
       
        System.out.println("objeto: "+o);
    }
}
