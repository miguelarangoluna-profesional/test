/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.dao;

import gmao.clinica.domain.equipo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface equipoDAO extends JpaRepository<equipo, Integer> {

    Long countBy();

    
    @Query(value = """
                   SELECT  e.descripcion, e.inventario, u.descripcion, p.prueba, s.tiposervicio,e.estado 
             FROM equipo e 
             INNER JOIN servicio s ON e.cod_servicio= s.codigo 
             INNER JOIN asignacion a ON a.cod_servicio = e.cod_servicio 
             INNER JOIN periodicidad p ON a.cod_periodo = p.codigo 
             INNER JOIN ubicacion u ON a.cod_ubicacion = u.codigo 
             WHERE s.tiposervicio = :tiposervicio""", nativeQuery = true)
    public List<Object[]> findEquiposByTipoServicio(@Param("tiposervicio") String tiposervicio);

    @Query(value = """
                   select codigo,descripcion from equipo where estadocronograma=false
                   """,nativeQuery = true)
    public List<Object[]> findConsultaespecial1();
    
}
