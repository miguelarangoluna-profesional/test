/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario implements Serializable{
    private static long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty (message = "Debe asignar un nombre para el usuario")
    private String username;
    
    @NotEmpty (message = "Debe asignar una clave")
    private String password;
    
    @ToString.Exclude
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<Rol> roles;
}
