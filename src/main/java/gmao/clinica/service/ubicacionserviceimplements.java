/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.ubicacionDAO;
import gmao.clinica.domain.ubicacion;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class ubicacionserviceimplements implements ubicacionservice{

    @Autowired
    private ubicacionDAO udao;
    
    @Override
    @Transactional(readOnly = true)
    public List<ubicacion> listaubicacion() {
        return (List<ubicacion>) udao.findAll();
    }

    @Override
    public void guardarubicacion(ubicacion u) {
        udao.save(u);
    }

    @Override
    public void eliminarubicacion(ubicacion u) {
        udao.delete(u);
    }

    @Override
    @Transactional(readOnly = true)
    public ubicacion buscarubicacion(ubicacion u) {
        return udao.findById(u.getCodigo()).orElse(null);
    }
    
}
