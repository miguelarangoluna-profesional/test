package gmao.clinica.service;

import gmao.clinica.dao.sistemaDAO;
import gmao.clinica.domain.sistema;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;




@Service
public class sistemaserviceimplements implements sistemaservice{

    @Autowired
    private sistemaDAO sisdao;

    @Override
    @Transactional(readOnly = true)
    public List<sistema> listasistema() {
        return (List<sistema>) sisdao.findAll();
    }

    @Override
    @Transactional
    public void guardarsistema(sistema s) {
        sisdao.save(s);
    }

    @Override
    @Transactional
    public void eliminarsistema(sistema s) {
        sisdao.delete(s);
    }

    @Override
    @Transactional(readOnly = true)
    public sistema buscarsistema(sistema s) {
        return sisdao.findById(s.getCodigo()).orElse(null);
    }

    @Override
    public List<Object[]> findactividadsistema() {
        return sisdao.findactividadsistema();
    }

    @Override
    public List<Object[]> buscaractividadyserviciosistema() {
        System.out.println("sisdao "+sisdao.buscaractividadyserviciosistema());
        return sisdao.buscaractividadyserviciosistema();
        
    }
    
}
