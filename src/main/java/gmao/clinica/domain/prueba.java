/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class prueba implements Serializable {
    private static final long SerialversionUID=1L;
    
    public prueba(String nombre, String apellido){
        this.nombre = nombre;
        this.apellido=apellido;
    }


    
    private Integer codigo;
    private String nombre;
    private String apellido;
    private Double salario;
    private String periodo;
    private String fecha;
    private String correo;
    private Date fecha1;
    
    
    
}
