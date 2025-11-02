/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.registroelaboracionDAO;
import gmao.clinica.domain.registroelaboracion;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class registroelaboracionserviceimplements implements registroelaboracionservice {
    
    @Autowired
    private registroelaboracionDAO registroelaboracionDAO;

    @Override
    @Transactional(readOnly = true)
    public List<registroelaboracion> listaregistroelaboracion() {
        return (List<registroelaboracion>) registroelaboracionDAO.findAll();
    }

    @Override
    @Transactional
    public void guardarregistroelaboracion(registroelaboracion re) {
        registroelaboracionDAO.save(re);
    }

    @Override
    @Transactional
    public void eliminarregistroelaboracion(registroelaboracion re) {
        registroelaboracionDAO.delete(re);
    }

    @Override
    @Transactional(readOnly = true)
    public registroelaboracion buscarregistroelaboracion(registroelaboracion re) {
        return registroelaboracionDAO.findById(re.getCodigo()).orElse(null);
    }
    
    
}
