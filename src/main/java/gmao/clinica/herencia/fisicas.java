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
public class fisicas extends caracteristicas{
   private String alto;
   private String color;
   private String largo;
   private Double peso;
}
