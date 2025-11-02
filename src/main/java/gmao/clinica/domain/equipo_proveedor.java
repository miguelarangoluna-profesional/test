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
@AllArgsConstructor
@NoArgsConstructor
public class equipo_proveedor implements Serializable {
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @JoinColumn(name = "cod_proveedor",referencedColumnName = "codigo_proveedor")
    @ManyToOne(cascade = {CascadeType.ALL,CascadeType.PERSIST,CascadeType.MERGE},fetch = FetchType.EAGER)
    private proveedor proveedor;
    
    @JoinColumn(name = "cod_equipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = {CascadeType.ALL,CascadeType.PERSIST,CascadeType.MERGE},fetch = FetchType.EAGER)
    private equipo equipo;
    
    
}
