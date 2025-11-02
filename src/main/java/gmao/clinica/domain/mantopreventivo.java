/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class mantopreventivo implements Serializable {
    private static final long serialversionUID=1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty(message = "Debe registrar un periodo")
    private String periodo;
    
    @JoinColumn(name = "codigo_equipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private equipo equi;
    
    
    
}
