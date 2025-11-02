/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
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
public class Rol implements Serializable {
    private static long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty
    private String namerol;
    
    
    @JoinColumn(name = "codigo_usuario",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private Usuario user;
    
    @JoinColumn(name = "codigo_usuarioprueba",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private usuarioprueba userprueba;
    
    
    @JoinColumn(name = "codigo_usuariopruebageneral",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private UsuarioPruebaGeneral usuariopruebageneral;
    
    
    
}
