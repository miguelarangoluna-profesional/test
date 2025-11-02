package gmao.clinica.service;

import gmao.clinica.dao.proveedorDAO;
import gmao.clinica.domain.proveedor;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class proveedorserviceimplements implements proveedorservice{

    @Autowired
    private proveedorDAO proveedordao;
    
    @Override
    @Transactional(readOnly = true)
    public List<proveedor> listaproveedor() {
        return (List<proveedor>) proveedordao.findAll();
    }

    @Override
    @Transactional
    public void guardarproveedor(proveedor p) {
        proveedordao.save(p);
    }

    @Override
    @Transactional
    public void eliminarproveedor(proveedor p) {
        proveedordao.delete(p);
    }

    @Override
    @Transactional(readOnly = true)
    public proveedor buscarproveedor(proveedor p) {
        return proveedordao.findById(p.getCodigo()).orElse(null);
    }
    
}
