/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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
public class otra_informacion implements Serializable {
    private static final long serialversionaUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty(message = "Debe digitar la marca")
    private String marca;
    
    @NotEmpty(message = "Debe digitar el modelo")
    private String modelo;
    
    @NotEmpty(message = "Debe digitar el serial")
    private String serial;
    
    @JoinColumn(name = "cod_dt",referencedColumnName = "codigo_datostecnicos")
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private datostecnicos datostecnicos;
}
