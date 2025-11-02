/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.rolDAO;
import gmao.clinica.domain.Rol;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class rolserviceimplements implements rolservice {

    @Autowired
    private rolDAO roldao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Rol> listarol() {
        return (List<Rol>) roldao.findAll();
    }

    @Override
    @Transactional
    public void guardarol(Rol rol) {
        roldao.save(rol);
    }

    @Override
    @Transactional
    public void eliminarol(Rol rol) {
        roldao.delete(rol);
    }

    @Override
    @Transactional(readOnly = true)
    public Rol buscarol(Rol rol) {
        return roldao.findById(rol.getCodigo()).orElse(null);
    }
    
}
