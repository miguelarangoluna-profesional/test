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
//@Entity
//@Data
public class cronograma_periodicidad implements Serializable {
    private static final long SerialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
//    @JoinColumn(name = "cod_periodo")
//    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
//    private periodicidad periodo;
//    
//    @JoinColumn(name = "cod_cronograma")
//    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
//    private cronograma cronograma;
}
