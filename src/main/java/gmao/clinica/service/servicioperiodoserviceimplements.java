package gmao.clinica.service;

import gmao.clinica.dao.servicioperiodoDAO;
import gmao.clinica.domain.servicio_periodo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;




@Service
public class servicioperiodoserviceimplements {//implements servicioperiodoservice {

//    @Autowired
//    private servicioperiodoDAO spdao;
//    
//    @Override
//    @Transactional(readOnly = true)
//    public List<servicio_periodo> listaservicioperiodo() {
//        return (List<servicio_periodo>) spdao.findAll();
//    }
//
//    @Override
//    @Transactional
//    public void guardarservicioperiodo(servicio_periodo sp) {
//        spdao.save(sp);
//    }
//
//    @Override
//    @Transactional
//    public void eliminarservicioperiodo(servicio_periodo sp) {
//        spdao.delete(sp);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public servicio_periodo buscarservicioperiodo(servicio_periodo sp) {
//        return spdao.findById(sp.getCodigo()).orElse(null);
//    }
//    
}
