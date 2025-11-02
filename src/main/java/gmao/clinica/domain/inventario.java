/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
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
public class inventario implements Serializable{
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "cod_equipo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty(message = "Debe digitar la fecha de registro")
    private String fecharegistro;
    
    
    @JoinColumn(name = "id_equipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL)
    private equipo equipoinventario;
    
}
