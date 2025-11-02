/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.compraDAO;
import gmao.clinica.domain.compra;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class compraserviceimplements implements compraservice{

    @Autowired
    private compraDAO compradao;
    
    
    @Override
    @Transactional(readOnly = true)
    public List<compra> listarcompra() {
        return (List<compra>) compradao.findAll();
    }

    @Override
    @Transactional
    public void eliminarcompra(compra p) {
        compradao.delete(p);
    }

    @Override
    @Transactional
    public void guardarcompra(compra p) {
        compradao.save(p);
    }

    @Override
    @Transactional(readOnly = true)
    public compra buscarcompra(compra p) {
        return compradao.findById(p.getCodigo()).orElse(null);
    }
    
    
    
    
}
