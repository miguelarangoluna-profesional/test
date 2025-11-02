/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.accesoriosDAO;
import gmao.clinica.domain.accesorios;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class accesoriosserviceimplements implements accesoriosservice {

    @Autowired
    private accesoriosDAO acdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<accesorios> listaccesorios() {
        return (List<accesorios>) acdao.findAll();
    }

    @Override
    @Transactional
    public void guardaraccesorios(accesorios ac) {
        acdao.save(ac);
    }

    @Override
    @Transactional
    public void eliminaraccesorios(accesorios ac) {
        acdao.delete(ac);
    }

    @Override
    @Transactional(readOnly = true)
    public accesorios buscaraccesorios(accesorios ac) {
        return acdao.findById(ac.getCodigo()).orElse(null);
    }

    
}
