/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import lombok.Data;
import lombok.ToString;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class caracteristicasfisicas implements Serializable {
    private static final long SerialversionUID = 1l;
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;
    
    @NotNull(message = "Este campo debe tener una ancho")
    private Double ancho;
    
    private Double largo;
    
    private Double fondo;
    
    private String color;
    
    private int numeropuertas;
    
    private String clasedesistema;
    
    private String capacidad;
    
    private Double temperatura;
    
    @JoinColumn(name = "codigo_caracteristicafisicas",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private equipo equipocaracteristicasfisicas;
    
    
}
