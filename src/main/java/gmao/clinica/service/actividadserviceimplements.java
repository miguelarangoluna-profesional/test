package gmao.clinica.service;

import gmao.clinica.dao.actividadDAO;
import gmao.clinica.domain.actividad;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class actividadserviceimplements implements actividadservice{

    @Autowired
    private actividadDAO actidao;
    
    
    @Override
    @Transactional(readOnly = true)
    public List<actividad> listaractividad() {
        return (List<actividad>) actidao.findAll();
    }

    @Override
    @Transactional
    public void guardaractividad(actividad a) {
        actidao.save(a);
    }

    @Override
    @Transactional
    public void eliminaractividad(actividad a) {
        actidao.delete(a);
    }

    @Override
    @Transactional(readOnly = true)
    public actividad buscaractividad(actividad a) {
        return actidao.findById(a.getCodigo()).orElse(null);
    }

   
    
}
