/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.cronograma;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface cronogramaservice {
    public List<cronograma> listarcronograma();
    
    public void guardarcronograma(cronograma cr);
    
    public void eliminarcronograma(cronograma cr);
    
    public cronograma buscarcronograma(cronograma cr);
    
    public List<Object[]> findCronogramaByServicio(String atributo);
    
    public List<Object[]> findCronogramaByEquipServiAsigPeriodicidad();
    
    public List<Object[]> findByServicioAsignacionPeriodicidadUbicacionEquipoCronograma();
    
    public List<Object[]> findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion();
    
    public List<Object[]> findbuscarmesbaseyperiodicidad(Integer codigoequipo);
    
    public List<Object[]> findbuscarestadonotificacion(boolean estado);
    
    public List<Object[]> findbuscarcodigonotificacion(String fecha,Integer codigoequipo);
}
