package gmao.clinica.dao;

import gmao.clinica.domain.mantenimientopreventivo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface mantenimientopreventivoDAO extends JpaRepository<mantenimientopreventivo, Integer> {

    @Query(value = """
                    select DISTINCT act.descripcionactividad from actividad act  inner join sistema sis on act.cod_sistema = sis.codigo
                    inner join relacioncronosist rcs on sis.codigo = rcs.cod_sistema
                    inner join cronograma cr on cr.codigo = rcs.cod_cronograma
                    inner join equipo eq on cr.cod_equipo = eq.codigo
                    where eq.codigo= :codigoequipo""", nativeQuery = true)
    public List<Object[]> findEquipoCodigo(@Param("codigoequipo") Integer codigo);

    @Query(value = """
            select DISTINCT 
            re.tarea,re.estado,re.fechareporte,re.fecha,
            eq.descripcion,eq.marca,eq.modelo,eq.serie,eq.inventario,
            op.nombrepersona,op.cargo,
            se.tiposervicio,
            per.periodofrecuencia,
            ubi.descripcion,
            cr.fecharegistro,
            ma.observaciondespuesdelservicio
            from equipo eq 
            inner join servicio se on se.codigo = eq.cod_servicio
            inner join asignacion asig on asig.cod_servicio = se.codigo
            inner join ubicacion ubi on ubi.codigo = asig.cod_ubicacion
            inner join periodicidad per on per.codigo = asig.cod_periodo
            inner join cronograma cr on cr.cod_equipo = eq.codigo
            inner join relacioncronosist rcs on rcs.cod_cronograma = cr.codigo
            inner join sistema si on si.codigo = rcs.cod_sistema
            inner join actividad act on act.cod_sistema = si.codigo
            inner join mantenimientopreventivo ma on ma.cod_cronograma = cr.codigo
            inner join reporte re on re.cod_reporte = ma.codigo
            inner join operario op on op.codigo = ma.cod_operario
            WHERE re.cod_reporte = :codigoreporte and re.fechareporte=:fechadelreporte       
            """, nativeQuery = true)
    public List<Object[]> findmantenimientopreventivo(@Param("codigoreporte") Integer codigo, @Param("fechadelreporte") String reporte);

    //findmantenimientopreventivo
    
    
    @Query(value = """
                   select 
                   se.tiposervicio,
                   eq.codigo,eq.descripcion,eq.marca,eq.modelo,eq.serie,
                   ubi.descripcion,
                   op.nombrepersona,op.cargo
                   from mantenimientopreventivo ma
                   inner join cronograma cr on cr.cod_equipo = ma.cod_cronograma
                   inner join relacioncronosist rcs on rcs.cod_cronograma = cr.codigo
                   inner join sistema si on si.codigo = rcs.cod_sistema
                   inner join equipo eq on eq.codigo = cr.cod_equipo
                   inner join servicio se on se.codigo = eq.cod_servicio
                   inner join asignacion asig on asig.cod_servicio= se.codigo
                   inner join periodicidad per on per.codigo = asig.cod_periodo
                   inner join ubicacion ubi on ubi.codigo = asig.cod_ubicacion
                   inner join actividad ac on ac.cod_sistema = si.codigo
                   inner join operario op on op.codigo = ma.cod_operario
                   where eq.codigo=:codigomantenimiento and eq.codigo=:periodo
                   """, nativeQuery = true)
    public List<Object[]> findencuentraubicacion(@Param("codigomantenimiento") Integer codigomanto, @Param("periodo") String frecuencia);

    
    
    @Query(value="""
                 select * from notificador noti
                 inner join equipo eq on eq.codigo = noti.cod_equipo
                 inner join cronograma cr on cr.cod_equipo = eq.codigo
                 inner join mantenimientopreventivo ma on ma.cod_cronograma=cr.codigo
                 inner join operario op on op.codigo=ma.cod_operario
                 """,nativeQuery = true)
    public List<Object[]> findconsultaespecial1();
    //findEquipoCodigo
}
