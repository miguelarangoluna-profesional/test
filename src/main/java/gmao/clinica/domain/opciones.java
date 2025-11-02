/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class opciones {
    private String nombre;
    private String descripcion;
    private boolean seleccionado;
}
