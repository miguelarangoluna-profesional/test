/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author miguelarcadioarangoluna
 */
public class test4<F> {
    private String nombre;
    
    private int documento;
    
    private double sueldo;

    public test4() {
    }

    public test4(String nombre, int documento, double sueldo) {
        this.nombre = nombre;
        this.documento = documento;
        this.sueldo = sueldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDocumento() {
        return documento;
    }

    public void setDocumento(int documento) {
        this.documento = documento;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return "test4{" + "nombre=" + nombre + ", documento=" + documento + ", sueldo=" + sueldo + '}';
    }
    
}
