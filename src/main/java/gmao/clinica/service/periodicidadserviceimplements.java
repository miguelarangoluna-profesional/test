/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.periodicidadDAO;
import gmao.clinica.domain.periodicidad;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class periodicidadserviceimplements implements periodicidadservice {

    @Autowired
    private periodicidadDAO periodicidadao;
    
    @Override
    @Transactional(readOnly = true)
    public List<periodicidad> listaperiodicidad() {
        return (List<periodicidad>) periodicidadao.findAll();
    }

    @Override
    @Transactional
    public void guardarperiodicidad(periodicidad p) {
        periodicidadao.save(p);
    }

    @Override
    @Transactional
    public void eliminarperiodicidad(periodicidad p) {
        periodicidadao.delete(p);
    }

    @Override
    @Transactional(readOnly = true)
    public periodicidad buscarperiodicidad(periodicidad p) {
        return periodicidadao.findById(p.getCodigo()).orElse(null);
    }
    
    
}
