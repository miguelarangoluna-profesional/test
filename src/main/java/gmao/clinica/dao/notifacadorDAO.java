/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.dao;

import gmao.clinica.domain.notificador;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface notifacadorDAO extends JpaRepository<notificador, Integer> {

    @Query(value = """
                 select eq.descripcion,cr.codigo,eq.codigo from cronograma cr
                 inner join equipo eq on eq.codigo = cr.cod_equipo
                 where eq.codigo=:atributo
                 """, nativeQuery = true)
    public List<Object[]> finddescripcionequipocodigocronogramaycodigoequipo(@Param("atributo") int atri);

    
    @Query(value="""
                 select DISTINCT noti.codigo"codigo notificador",noti.fecha,noti.estado,eq.codigo "codigo equipo"  from reporte re
                 inner join mantenimientopreventivo ma on ma.codigo = re.cod_reporte
                 inner join cronograma cr on cr.codigo = ma.cod_cronograma
                 inner join equipo eq on eq.codigo = cr.cod_equipo
                 inner join notificador noti on noti.cod_equipo = eq.codigo
                 """,nativeQuery = true)
    public List<Object[]> findconsultaestadonotificaciones();
    
}
