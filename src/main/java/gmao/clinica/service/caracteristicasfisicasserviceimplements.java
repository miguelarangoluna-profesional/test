/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.caracteristicasficasDAO;
import gmao.clinica.domain.caracteristicasfisicas;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class caracteristicasfisicasserviceimplements implements caracteristicasfisicasservice{

    @Autowired
    private caracteristicasficasDAO cfdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<caracteristicasfisicas> listacarasteristicasfisicas() {
        return (List<caracteristicasfisicas>) cfdao.findAll();
    }

    @Override
    @Transactional
    public void eliminarcaracteristicasfisicas(caracteristicasfisicas cf) {
        cfdao.delete(cf);
    }

    @Override
    @Transactional
    public void guardarcaracteristicasfisicas(caracteristicasfisicas cf) {
        cfdao.save(cf);
    }

    @Override
    @Transactional(readOnly = true)
    public caracteristicasfisicas buscarcaracteristicasfisicas(caracteristicasfisicas cf) {
        return cfdao.findById(cf.getCodigo()).orElse(null);
    }

    
    
}
