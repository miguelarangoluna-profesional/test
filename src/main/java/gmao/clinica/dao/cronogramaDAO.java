package gmao.clinica.dao;

import gmao.clinica.domain.cronograma;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface cronogramaDAO extends JpaRepository<cronograma, Integer> {

    @Query(value = " select se.tiposervicio,eq.descripcion,pe.descripcionperiodicidad, ub.descripcion from cronograma cr "
            + " inner join equipo eq on eq.codigo = cr.cod_equipo"
            + " inner join servicio se on se.codigo = eq.cod_servicio"
            + " inner join asignacion asi on asi.cod_servicio = se.codigo"
            + " inner join periodicidad pe on pe.codigo = asi.cod_periodo"
            + " inner join ubicacion ub on ub.codigo = asi.cod_ubicacion"
            + " where eq.descripcion = :atributo", nativeQuery = true)
    public List<Object[]> findCronogramaByServicio(@Param("atributo") String atri);

    @Query(value = """
                    select cr.codigo, eq.descripcion,per.periodofrecuencia,ser.tiposervicio,cr.recordarme,per.descripcionperiodicidad from cronograma cr 
                    inner join equipo eq on eq.codigo = cr.cod_equipo
                    inner join servicio ser on ser.codigo = eq.cod_servicio
                    inner join asignacion asi on asi.cod_servicio = ser.codigo
                    inner join periodicidad per on per.codigo = asi.cod_periodo
                    order by cr.codigo asc """, nativeQuery = true)
    public List<Object[]> findCronogramaByEquipServiAsigPeriodicidad();
                        //findCronogramaByEquipServiAsigPeriodicidad()

    @Query(value = """
                   select eq.codigo, eq.descripcion, se.tiposervicio, per.descripcionperiodicidad,
                    ubi.descripcion, per.periodofrecuencia from servicio se
                    inner join asignacion asg on se.codigo = asg.cod_servicio
                    inner join periodicidad per on per.codigo = asg.cod_periodo
                    inner join ubicacion ubi on ubi.codigo = asg.cod_ubicacion
                    inner join equipo eq on eq.cod_servicio=se.codigo
                    inner join cronograma cr on cr.cod_equipo=eq.codigo
                    order by eq.codigo asc """, nativeQuery = true)
    public List<Object[]> findByServicioAsignacionPeriodicidadUbicacionEquipoCronograma();
                        //findByServicioAsignacionPeriodicidadUbicacionEquipoCronograma()
                        
    @Query(value = """ 
                   select DISTINCT se.tiposervicio, per.descripcionperiodicidad,per.periodofrecuencia,eq.descripcion,cr.recordarme,eq.codigo from cronograma cr 
                    inner join equipo eq on eq.codigo = cr.cod_equipo
                    inner join servicio se on se.codigo = eq.cod_servicio
                    inner join asignacion asig on asig.cod_servicio= se.codigo
                    inner join periodicidad per on per.codigo = asig.cod_periodo
                    inner join ubicacion ubi on ubi.codigo = asig.cod_ubicacion""", nativeQuery = true)
    public List<Object[]> findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion();
    
    
    @Query(value = """
                 select DISTINCT per.descripcionperiodicidad,per.periodofrecuencia,eq.descripcion,cr.recordarme from cronograma cr 
                 inner join equipo eq on eq.codigo = cr.cod_equipo
                 inner join servicio se on se.codigo = eq.cod_servicio
                 inner join asignacion asig on asig.cod_servicio= se.codigo
                 inner join periodicidad per on per.codigo = asig.cod_periodo
                 inner join ubicacion ubi on ubi.codigo = asig.cod_ubicacion
                 where eq.codigo=:codigoequipo
                 """,nativeQuery = true)
    public List<Object[]> findbuscarmesbaseyperiodicidad(@Param("codigoequipo") Integer codequipo);
    
    
    
    @Query(value = """
                   select Distinct noti.estado,se.tiposervicio, per.descripcionperiodicidad,per.periodofrecuencia,eq.descripcion,noti.fecha,eq.codigo,noti.codigo from cronograma cr 
                   inner join equipo eq on eq.codigo = cr.cod_equipo
                   inner join servicio se on se.codigo = eq.cod_servicio
                   inner join asignacion asig on asig.cod_servicio= se.codigo
                   inner join periodicidad per on per.codigo = asig.cod_periodo
                   inner join ubicacion ubi on ubi.codigo = asig.cod_ubicacion
                   inner join notificador noti on noti.cod_equipo = eq.codigo
                   where noti.estado=:estadosolicitud
                   """,nativeQuery = true)
    public List<Object[]> findbuscarestadonotificacion(@Param("estadosolicitud") boolean estado);
    
    
    @Query(value="""
                 select 
                 eq.descripcion,eq.codigo,eq.serie,
                 noti.fecha,noti.estado,noti.codigo,
                 op.nombrepersona
                 from notificador noti
                 inner join equipo eq on eq.codigo = noti.cod_equipo
                 inner join cronograma cr on cr.cod_equipo = eq.codigo
                 inner join mantenimientopreventivo ma on ma.cod_cronograma=cr.codigo
                 inner join operario op on op.codigo=ma.cod_operario
                 where noti.fecha=:fechaprogramada and eq.codigo=:codequipo
                 """,nativeQuery = true)
    public List<Object[]> findbuscarcodigonotificacion(@Param("fechaprogramada") String fecha,@Param("codequipo") Integer codigoequipo );
    
}