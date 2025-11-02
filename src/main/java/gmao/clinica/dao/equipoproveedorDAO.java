/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.dao;

import gmao.clinica.domain.equipo_proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface equipoproveedorDAO extends JpaRepository<equipo_proveedor,Integer>{
    Long countBy();
}
