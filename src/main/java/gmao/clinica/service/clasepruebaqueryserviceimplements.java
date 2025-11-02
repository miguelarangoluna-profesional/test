/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.clasepruebaqueryDAO;
import gmao.clinica.domain.clasepruebaquery;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class clasepruebaqueryserviceimplements implements clasepruebaqueryservice{
    
    @Autowired
    private clasepruebaqueryDAO clastestDAO;
    
    public List<clasepruebaquery> listaclasepruebaqueryservice(){
        return (List<clasepruebaquery>) clastestDAO.findAll();
    }
    
    public void guardar (clasepruebaquery cl){
        clastestDAO.save(cl);
    }
    
    public void eliminar (clasepruebaquery cl){
        clastestDAO.delete(cl);
    }
    
    public clasepruebaquery encontrarclasepruebaquery (clasepruebaquery cl){
        return clastestDAO.findById(cl.getCodigo()).orElse(null);
    }

    @Override
    public List<clasepruebaquery> consultaespecial(Integer codigo) {
        return (List<clasepruebaquery>) clastestDAO.consultaespecial(codigo);
    }

    
    
}
