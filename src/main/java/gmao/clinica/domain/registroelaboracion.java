/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import lombok.Data;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Data
@Entity
public class registroelaboracion implements Serializable {
    private static final long SerialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo; 
    
    @NotEmpty(message = "El campo responsable debe ser digitado")
    private String responsable;
    
    @NotEmpty(message = "El campo cargo debe ser digitado")
    private String cargo;
    
    @JoinColumn(name = "codigo_regitroelaboracionequipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL)
    private equipo registroelaboracionequipo;
}
