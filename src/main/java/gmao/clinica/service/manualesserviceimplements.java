/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.manualesDAO;
import gmao.clinica.domain.manuales;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class manualesserviceimplements implements manualesservice{

    @Autowired
    private manualesDAO mdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<manuales> listamanuales() {
        return (List<manuales>) mdao.findAll();
    }

    @Override
    @Transactional
    public void guardarmanuales(manuales mn) {
        mdao.save(mn);
    }

    @Override
    @Transactional
    public void eliminarmanuales(manuales mn) {
        mdao.delete(mn);
    }

    @Override
    @Transactional(readOnly = true)
    public manuales buscarmanuales(manuales mn) {
        return mdao.findById(mn.getCodigo()).orElse(null);
    }
    
}
