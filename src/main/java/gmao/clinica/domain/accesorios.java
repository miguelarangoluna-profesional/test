/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.Data;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class accesorios implements Serializable{
    public static final long SerialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer codigo;
    
    public Integer cantidad;
    
    public String descripcion;
    
    @JoinColumn(name = "codigo_equipoaccesorios",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL)
    public equipo accesoriosequipo;
    
    
}
