/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.registrafechadao;
import gmao.clinica.domain.registrafecha;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class registrafechaserviceimplements implements registrafechaservice{

    @Autowired
    private registrafechadao rfdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<registrafecha> listarfecha() {
        return (List<registrafecha>) rfdao.findAll();
    }

    @Override
    @Transactional
    public void guardarfecha(registrafecha rf) {
        rfdao.save(rf);
    }

    @Override
    @Transactional
    public void eliminarfecha(registrafecha rf) {
        rfdao.delete(rf);
    }

    @Override
    @Transactional(readOnly = true)
    public registrafecha buscarfecha(registrafecha rf) {
        return rfdao.findById(rf.getCodigo()).orElse(null);
    }
    
}
