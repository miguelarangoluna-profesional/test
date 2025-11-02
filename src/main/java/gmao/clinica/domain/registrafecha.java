/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Date;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class registrafecha implements Serializable{
    private static final long serialversionUID=1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String descripcion;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fecha;
    
    private String nombre;
    
    /*
    @DateTimeFormat(pattern = "yyyy-MM-dd")
private Date fecha;

    */
}
