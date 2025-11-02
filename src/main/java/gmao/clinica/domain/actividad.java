/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class actividad implements Serializable {
    private static final long serialversionuid=1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String descripcionactividad;
    
    private String fecha_registro;
    
    private boolean estado;
    
    private String condicion;
    
    @ToString.Exclude
    @JoinColumn(name = "cod_sistema",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.MERGE,fetch = FetchType.LAZY)
    private sistema sistma;
    
}
