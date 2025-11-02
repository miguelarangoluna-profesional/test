/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */


//@Data
//@AllArgsConstructor
//@NoArgsConstructor
public class OpcionCheckbox {
    private String nombre;
    private String descripcion;
    private boolean seleccionado;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public OpcionCheckbox() {
    }

    public OpcionCheckbox(String nombre, String descripcion, boolean seleccionado) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.seleccionado = seleccionado;
    }

    
    
    
    public OpcionCheckbox(String nombre, boolean seleccionado) {
        this.nombre = nombre;
        this.seleccionado = seleccionado;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;
    }

    @Override
    public String toString() {
        return "OpcionCheckbox{" + "nombre=" + nombre + ", descripcion=" + descripcion + ", seleccionado=" + seleccionado + '}';
    }

    
    
}
