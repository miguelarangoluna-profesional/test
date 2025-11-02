/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.datostecnicosDAO;
import gmao.clinica.domain.datostecnicos;
import gmao.clinica.domain.equipo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class datostecnicosserviceimplements implements datostecnicosservice{

    @Autowired
    private datostecnicosDAO dtdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<datostecnicos> listadatostecnicos() {
        return (List<datostecnicos>) dtdao.findAll();
    }

    @Override
    @Transactional()
    public void guardardatostecnicos(datostecnicos dt) {
        dtdao.save(dt);
    }

    @Override
    @Transactional()
    public void eliminardatostecnicos(datostecnicos dt) {
        dtdao.delete(dt);
    }

    @Override
    @Transactional(readOnly = true)
    public datostecnicos buscardatotecnico(datostecnicos dt) {
        return dtdao.findById(dt.getCodigo()).orElse(null);
    }

    
    @Override
    public List<equipo> listadatostecnicosequipos() {
        return (List<equipo>) dtdao.findall1();
    }
    
    
    
}
