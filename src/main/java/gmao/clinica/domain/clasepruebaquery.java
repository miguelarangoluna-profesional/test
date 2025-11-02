/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.io.Serializable;
import lombok.Data;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class clasepruebaquery implements Serializable {
    private static final long serialversionUID = 1l;
    
    @Id
    private Integer codigo;
    
    private String descripcion;
    
    private String fecha;
    
    
}
