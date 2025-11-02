/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.otrainformacionDAO;
import gmao.clinica.domain.otra_informacion;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class otrainformacionserviceimplements implements otrainformacionservice {

    
    @Autowired
    private otrainformacionDAO oidao;
    
    @Override
    @Transactional(readOnly = true)
    public List<otra_informacion> listarotrainformacion() {
        return (List<otra_informacion>) oidao.findAll();
    }

    @Override
    @Transactional
    public void guardarotrainformacion(otra_informacion oi) {
        oidao.save(oi);
    }

    @Override
    @Transactional
    public void eliminarotrainformacion(otra_informacion oi) {
        oidao.delete(oi);
    }

    @Override
    @Transactional(readOnly = true)
    public otra_informacion buscarotrainformacion(otra_informacion oi) {
        return oidao.findById(oi.getCodigo()).orElse(null);
    }
    
}
