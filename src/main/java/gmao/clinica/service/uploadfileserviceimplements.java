/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.uploadfileDAO;
import gmao.clinica.domain.uploadfile;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class uploadfileserviceimplements implements uploadfileservice {

    @Autowired
    private uploadfileDAO uploadDAO;
    
    @Override
    @Transactional(readOnly = true)
    public List<uploadfile> listarchivo() {
        return (List<uploadfile>) uploadDAO.findAll();
    }

    @Override
    @Transactional
    public void guardarfile(uploadfile uf) {
        uploadDAO.save(uf);
    }

    @Override
    @Transactional
    public void eliminar(uploadfile uf) {
        uploadDAO.delete(uf);
    }

    @Override
    @Transactional(readOnly = true)
    public uploadfile encontrararchivo(uploadfile uf) {
        return uploadDAO.findById(uf.getCodigo()).orElse(null);
    }
    
}
