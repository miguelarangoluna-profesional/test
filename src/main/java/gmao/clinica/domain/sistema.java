/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class sistema implements Serializable {
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String descripcion;
    
    private String fecharegistro;
    
    
    @ToString.Exclude
    @OneToMany(mappedBy = "sistma",cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    private List<actividad> listasistema;
    
    
}
