/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.cronogramaDAO;
import gmao.clinica.domain.cronograma;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class cronogramaserviceimplements implements cronogramaservice{

    @Autowired
    private cronogramaDAO crondao;
    
    @Override
    @Transactional(readOnly = true)
    public List<cronograma> listarcronograma() {
        return (List<cronograma>) crondao.findAll();
    }

    @Override
    @Transactional
    public void guardarcronograma(cronograma cr) {
        crondao.save(cr);
    }

    @Override
    @Transactional
    public void eliminarcronograma(cronograma cr) {
        crondao.delete(cr);
    }

    @Override
    @Transactional(readOnly = true)
    public cronograma buscarcronograma(cronograma cr) {
        return crondao.findById(cr.getCodigo()).orElse(null);
    }

    @Override
    public List<Object[]> findCronogramaByServicio(String atributo) {
        return crondao.findCronogramaByServicio(atributo);
    }

    @Override
    public List<Object[]> findCronogramaByEquipServiAsigPeriodicidad() {
        return crondao.findCronogramaByEquipServiAsigPeriodicidad();
    }

    @Override
    public List<Object[]> findByServicioAsignacionPeriodicidadUbicacionEquipoCronograma() {
        return crondao.findByServicioAsignacionPeriodicidadUbicacionEquipoCronograma();
    }

    @Override
    public List<Object[]> findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion() {
        return crondao.findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion();
    }

    @Override
    public List<Object[]> findbuscarmesbaseyperiodicidad(Integer codigoequipo) {
        return crondao.findbuscarmesbaseyperiodicidad(codigoequipo);
    }

    @Override
    public List<Object[]> findbuscarestadonotificacion(boolean estado) {
        return crondao.findbuscarestadonotificacion(estado);
    }

    @Override
    public List<Object[]> findbuscarcodigonotificacion(String fecha, Integer codigoequipo) {
        return crondao.findbuscarcodigonotificacion(fecha, codigoequipo);
    }
    
}
