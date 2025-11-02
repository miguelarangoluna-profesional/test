/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.servicioDAO;
import gmao.clinica.domain.servicio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class servicioserviceimplements implements servicioservice{

    @Autowired
    private servicioDAO servicedao;
    
    @Override
    @Transactional(readOnly = true)
    public List<servicio> listarservicio() {
        return (List<servicio>) servicedao.findAll();
    }

    @Override
    @Transactional
    public void guardarservicio(servicio s) {
        servicedao.save(s);
    }

    @Override
    @Transactional
    public void eliminarservicio(servicio s) {
        servicedao.delete(s);
    }

    @Override
    @Transactional(readOnly = true)
    public servicio buscarservicio(servicio s) {
        return servicedao.findById(s.getCodigo()).orElse(null);
    }
    
    
    
//    public void eliminartodo(servicio s){
//        servicedao.deleteAll();
//    }
}
