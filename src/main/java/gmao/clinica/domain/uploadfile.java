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
public class uploadfile implements Serializable{
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String namefile;
    
    private String rutafile;
    
    
    @JoinColumn(name = "codigo_uploadequipo", referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.MERGE)
    private equipo listaequipo;
    
    
}
