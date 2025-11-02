/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.herencia;

import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true)
public class electricas extends caracteristicas{
    private Double voltaje;
    private Double corriente;
    private Double frecuencia;
}
