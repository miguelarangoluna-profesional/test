/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.dao;

import gmao.clinica.domain.relacioncronosist;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface relacioncronosistDAO extends JpaRepository<relacioncronosist, Integer>{
    
    @Query(value = " select * from relacioncronosist", nativeQuery = true)
    public List<Object[]> listarelacioncronogramasistema();
    
}
