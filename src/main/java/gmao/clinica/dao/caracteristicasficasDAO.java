/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.dao;

import gmao.clinica.domain.caracteristicasfisicas;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface caracteristicasficasDAO extends JpaRepository<caracteristicasfisicas, Integer> {
    
//    @Query("select e.descripcion from caracteristicasfisicas cf join equipo e  on e.codigo = cf.equipocaracteristicasfisicas.codigo where cf.codigo =:cod")
//    public List<caracteristicasfisicas> consultaespecial(@Param("cod") Integer codigoequipo);
    
    /*
    @Query("select s.codigo from servicio s where s.descripcion=:nombre")
    public List<calendariotributario> findall(@Param("nombre") String pa);
    
    @Query("select ct from calendariotributario ct join servicio s on s.codigo = ct.service.codigo where ct.codigo=:codigoct  ")
    public calendariotributario findAll1(@Param("codigoct") Integer codigo);
    */
}
