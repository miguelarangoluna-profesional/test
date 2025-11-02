/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class usuarioprueba implements Serializable{
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String username;
    
    private String clave;
    
    @OneToMany(mappedBy = "userprueba",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<Rol> rol_usuarioprueba;
    
    
    
}
