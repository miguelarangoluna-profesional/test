/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.herencia;

import gmao.clinica.dominio.equipo1;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class caracteristicas extends equipo1{
    private String marca;
    private String modelo;
    private String serie;
    private equipo1 equipo;
    
    
}
