package gmao.clinica.service;

import gmao.clinica.dao.equipos_serviciodao;
import gmao.clinica.domain.equipo_servicio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class equipo_servicio_service_implements {//implements equipo_servicio_service {
//
//    @Autowired
//    private equipos_serviciodao equipo_servicio_dao;
    
//    @Override
//    @Transactional(readOnly = true)
//    public List<equipo_servicio> listarequipos_servicios() {
//        return (List<equipo_servicio>) equipo_servicio_dao.findAll();
//    }
//
//    @Override
//    @Transactional
//    public void guardar_equipo_servicio(equipo_servicio es) {
//        equipo_servicio_dao.save(es);
//    }
//
//    @Override
//    @Transactional
//    public void eliminar_equipo_servicio(equipo_servicio es) {
//        equipo_servicio_dao.delete(es);
//    }
//
////    @Override
////    @Transactional(readOnly = true)
////    public equipo_servicio buscar_equipo_servicio(equipo_servicio es) {
////        return equipo_servicio_dao.findById(es.getCodigo()).orElse(null);
////    }
//
//    @Override
//    public Long lista_count_equipo_servicio() {
//        return equipo_servicio_dao.count();
////        return equipo_servicio_dao.countBy();
//    }
    
}
