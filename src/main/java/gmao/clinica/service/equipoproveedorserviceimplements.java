/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.equipoproveedorDAO;
import gmao.clinica.domain.equipo_proveedor;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class equipoproveedorserviceimplements implements equipoproveedorservice {

    @Autowired
    private equipoproveedorDAO epdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<equipo_proveedor> Listarequipoproveedor() {
        return (List<equipo_proveedor>) epdao.findAll();
    }

    @Override
    @Transactional
    public void guardarequipoproveedor(equipo_proveedor ep) {
        epdao.save(ep);
    }

    @Override
    @Transactional
    public void eliminarequipoproveedor(equipo_proveedor ep) {
        epdao.delete(ep);
    }

    @Override
    @Transactional(readOnly = true)
    public equipo_proveedor buscarequipoproveedor(equipo_proveedor ep) {
        return epdao.findById(ep.getCodigo()).orElse(null);
    }

    @Override
    public Long listadeequiposproveedor() {
        return epdao.count();
    }
    
}
