/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class datosgenerales implements Serializable {
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigogeneral")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty(message = "No puede estar vacio el campo descripcion")
    private String descripcion;
    
    @NotEmpty(message = "No puede estar vacio el campo marca")
    private String marca;
    
    @NotEmpty(message = "No puede estar vacio el campo modelo")
    private String modelo;
    
    @NotEmpty(message = "No puede estar vacio el campo fecha")
    private String fecha;
    
    @NotEmpty(message = "Debe digitar la descripcion")
    private String voltaje;
    
    @NotNull(message = "Debe digitar el corriente")
    private Double corriente;
    
    @NotNull(message = "Debe digitar el frecuencia")
    private Double frecuencia;
    
    
    
}
