/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.dao;

import gmao.clinica.domain.datostecnicos;
import gmao.clinica.domain.equipo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface datostecnicosDAO extends JpaRepository<datostecnicos, Integer>{
    
    /*
    @Query("select s.codigo from servicio s where s.descripcion=:nombre")
    public List<calendariotributario> findall(@Param("nombre") String pa);

    @Query("select ct from calendariotributario ct join servicio s on s.codigo = ct.service.codigo where ct.codigo=:codigoct  ")
    public calendariotributario findAll1(@Param("codigoct") Integer codigo);
    */
    
    @Query("select dt.voltaje,dt.corriente,dt.frecuencia,e.descripcion,e.modelo, e.marca,e.fecha from equipo e join datostecnicos dt on e.codigo=dt.codigo")
    public List<equipo> findall1();
    
}
