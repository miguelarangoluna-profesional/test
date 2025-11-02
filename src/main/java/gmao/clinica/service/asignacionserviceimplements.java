/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.asignacionDAO;
import gmao.clinica.domain.asignacion;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class asignacionserviceimplements implements asignacionservice {

    @Autowired
    private asignacionDAO adao;
    
    @Override
    @Transactional(readOnly = true)
    public List<asignacion> listaasignacion() {
        return adao.findAll();
    }

    @Override
    @Transactional
    public void guardarasignacion(asignacion a) {
        adao.save(a);
    }

    @Override
    @Transactional
    public void eliminarasignacion(asignacion a) {
        adao.delete(a);
    }

    @Override
    @Transactional(readOnly = true)
    public asignacion buscarasignacion(asignacion a) {
        return adao.findById(a.getCodigo()).orElse(null);
    }
    
}
