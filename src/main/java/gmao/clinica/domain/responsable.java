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
@NoArgsConstructor
@AllArgsConstructor
public class responsable implements Serializable{
    private static final long SerialversionUID=1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty(message = "El campo nombre debe ser registrado")
    private String nombre;
    
    @NotEmpty(message = "E registrar el campo apellido")
    private String apellido;
    
    @NotEmpty(message = "Este registrar el campo correo")
    private String correo;
    
    @NotEmpty(message = "Este registrar el campo cargo")
    private String cargo;
    
    
}
