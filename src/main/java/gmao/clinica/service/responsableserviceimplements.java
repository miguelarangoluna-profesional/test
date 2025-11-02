/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.responsableDAO;
import gmao.clinica.domain.responsable;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class responsableserviceimplements implements responsableservice{

    @Autowired
    private responsableDAO responsabledao;
    
    
    @Override
    @Transactional(readOnly = true)
    public List<responsable> listaresponsable() {
        return (List<responsable>) responsabledao.findAll();
    }

    @Override
    @Transactional
    public void guardaresponsable(responsable r) {
        responsabledao.save(r);
    }

    @Override
    @Transactional
    public void eliminaresponsable(responsable r) {
        responsabledao.delete(r);
    }

    @Override
    @Transactional(readOnly = true)
    public responsable encuentraresponsable(responsable r) {
        return responsabledao.findById(r.getCodigo()).orElse(null);
    }
    
}
