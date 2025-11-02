/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.imagendao;
import gmao.clinica.domain.imagenes;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class imagenserviceimplements implements imagenservice{

    @Autowired
    private imagendao imdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<imagenes> listaimagenes() {
        return (List<imagenes>) imdao.findAll();
    }

    @Override
    @Transactional
    public void guardarimagen(imagenes i) {
        imdao.save(i);
    }

    @Override
    @Transactional
    public void eliminarimagen(imagenes i) {
        imdao.delete(i);
    }

    @Override
    @Transactional(readOnly = true)
    public imagenes buscarimagen(imagenes i) {
        return imdao.findById(i.getCodigo()).orElse(null);
    }
    
}
