/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class reporte implements Serializable {

    private static final long serialversionUID = 1l;

    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    private String fecha;
    
    private String tarea;
    
    private String estado;
    
    private String fechareporte;
    
    @JoinColumn(name = "cod_reporte",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    private mantenimientopreventivo mantenimientopreven;

}
