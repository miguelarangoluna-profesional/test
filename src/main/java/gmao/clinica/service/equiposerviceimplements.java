package gmao.clinica.service;

import gmao.clinica.dao.equipoDAO;
import gmao.clinica.domain.equipo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;





@Service
public class equiposerviceimplements implements equiposervice{

    @Autowired
    private equipoDAO equipodao;
    
    @Override
    @Transactional(readOnly = true)
    public List<equipo> listarequipo() {
        return (List<equipo>) equipodao.findAll();
    }

    @Override
    @Transactional()
    public void guardarequipo(equipo e) {
        equipodao.save(e);
    }

    @Override
    @Transactional()
    public void eliminarequipo(equipo e) {
        equipodao.delete(e);
    }

    @Override
    @Transactional(readOnly = true)
    public equipo buscararequipo(equipo e) {
        return equipodao.findById(e.getCodigo()).orElse(null);
    }
    
    
    @Override
    public Long contadorequipos(){
        return equipodao.countBy();
    }

    
    //esta linea se debe quitar 
    @Override
    @Transactional()
    public List<Object[]> findEquiposByTipoServicio(String tiposervicio) {
        return equipodao.findEquiposByTipoServicio(tiposervicio);
    }

    @Override
    public List<Object[]> findConsultaespecial1() {
        return equipodao.findConsultaespecial1();
    }

        
}
