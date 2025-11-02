/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.operarioDAO;
import gmao.clinica.domain.operario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class operarioserviceimplements implements operarioservice{

    @Autowired
    private operarioDAO opedao;
    
    @Override
    @Transactional(readOnly = true)
    public List<operario> listaoperarios() {
        return (List<operario>) opedao.findAll();
    }

    @Override
    @Transactional
    public void guardaroperario(operario o) {
        opedao.save(o);
    }

    @Override
    @Transactional
    public void eliminaroperario(operario o) {
        opedao.delete(o);
    }

    @Override
    @Transactional(readOnly = true)
    public operario buscaroperario(operario o) {
        return opedao.findById(o.getCodigo()).orElse(null);
    }
    
}
