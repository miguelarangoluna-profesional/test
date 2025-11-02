package gmao.clinica.dao;

import gmao.clinica.domain.sistema;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface sistemaDAO extends JpaRepository<sistema, Integer> {

    @Query(value = """
                    select si.codigo, si.descripcion, si.fecharegistro, act.descripcionactividad,act.codigo from sistema si
                    inner join actividad act on act.cod_sistema = si.codigo
                    order by si.descripcion desc """, nativeQuery = true)
    public List<Object[]> findactividadsistema();

    /*
    JPQL
      @Query(value = " select si.codigo, si.descripcion, si.fecharegistro, act.descripcionactividad from sistema si "
            + " inner join actividad act on act.cod_sistema = si.codigo"
            + " order by si.descripcion desc", nativeQuery = true)
    public List<Object[]> findactividadsistema();
    
    
    Conaulta nativa
    @Query(value = " select si.codigo, si.descripcion, si.fecharegistro, act.descripcionactividad from sistema si "
            + " inner join actividad act on act.cod_sistema = si.codigo"
            + " order by si.descripcion desc", nativeQuery = true)
    public List<Object[]> findactividadsistema();
     */
    @Query(value = " select * from sistema  ", nativeQuery = true)
    public List<Object[]> buscaractividadyserviciosistema();

}
