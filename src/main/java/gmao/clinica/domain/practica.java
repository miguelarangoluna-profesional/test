/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import java.util.Date;

/**
 *
 * @author miguelarcadioarangoluna
 */
public class practica {

    private Integer codigo;
    private String nombre;
    private String apellido;
    private Double salario;
    private String periodo;
    private String fecha;
    private String correo;
    private Date fecha1;

    public practica() {
    }

    public practica(Integer codigo, String nombre, String apellido, Double salario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.salario = salario;
    }
    

    public practica(Integer codigo, String nombre, String apellido, Double salario, String periodo, String fecha, String correo, Date fecha1) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.salario = salario;
        this.periodo = periodo;
        this.fecha = fecha;
        this.correo = correo;
        this.fecha1 = fecha1;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Date getFecha1() {
        return fecha1;
    }

    public void setFecha1(Date fecha1) {
        this.fecha1 = fecha1;
    }

    @Override
    public String toString() {
        return "practica{" + "codigo=" + codigo + ", nombre=" + nombre + ", apellido=" + apellido + ", salario=" + salario + ", periodo=" + periodo + ", fecha=" + fecha + ", correo=" + correo + ", fecha1=" + fecha1 + '}';
    }

}
