package gmao.clinica.service;

import gmao.clinica.dao.garantiaDAO;
import gmao.clinica.domain.garantia;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class garantiaserviceimplements implements garantiaservice {

    @Autowired
    private garantiaDAO gdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<garantia> listagarantia() {
        return (List<garantia>) gdao.findAll();
    }

    @Override
    @Transactional
    public void guardargarantia(garantia gr) {
        gdao.save(gr);
    }

    @Override
    @Transactional
    public void eliminargarantia(garantia gr) {
        gdao.delete(gr);
    }

    @Override
    @Transactional(readOnly = true)
    public garantia buscargarantia(garantia gr) {
        return gdao.findById(gr.getCodigo()).orElse(null);
    }
    
}
