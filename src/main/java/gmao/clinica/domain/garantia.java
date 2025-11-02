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
public class garantia implements Serializable{
    public static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    
    private Integer anogarantia;
    
    
    private String proveedorequipogarantia;
    
    
    @JoinColumn(name = "codigo_garantiaequipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private equipo garantiaequipo;
}
