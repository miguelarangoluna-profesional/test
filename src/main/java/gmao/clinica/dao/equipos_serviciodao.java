/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.dao;

import gmao.clinica.domain.equipo_servicio;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface equipos_serviciodao {//extends JpaRepository<equipo_servicio, Integer> {
    Long countBy();
}
