/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.reporteDAO;
import gmao.clinica.domain.reporte;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class reporteserviceimplements implements reporteservice{

    @Autowired
    private reporteDAO redao;
    
    
    @Override
    @Transactional(readOnly = true)
    public List<reporte> listareporte() {
        return (List<reporte>) redao.findAll();
    }

    @Override
    @Transactional
    public void guardareporte(reporte r) {
        redao.save(r);
    }

    @Override
    @Transactional
    public void eliminareporte(reporte r) {
        redao.delete(r);
    }

    @Override
    @Transactional(readOnly = true)
    public reporte buscareporte(reporte r) {
        return redao.findById(r.getCodigo()).orElse(null);
    }

    @Override
    @Transactional
    public void guardareportecompleto(List<reporte> r) {
        redao.saveAll(r);
    }
    
}
