/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class manuales implements Serializable  {
    public static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer codigo;
    
    public String manualoperaciones;
    
    public String manualservicio;
    
    
    @JoinColumn(name = "codigo_manualequipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL)
    public equipo manualequipos;
}
