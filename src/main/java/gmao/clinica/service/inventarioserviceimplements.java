/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.inventarioDAO;
import gmao.clinica.domain.inventario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class inventarioserviceimplements implements inventarioservice{

    @Autowired
    private inventarioDAO inventariodao;
    
    @Override
    @Transactional(readOnly = true)
    public List<inventario> listarinventario() {
        return (List<inventario>) inventariodao.findAll();
    }

    @Override
    @Transactional
    public void guardarinventario(inventario i) {
        inventariodao.save(i);
    }

    @Override
    @Transactional
    public void eliminarinventario(inventario i) {
        inventariodao.delete(i);
    }

    @Override
    @Transactional(readOnly = true)
    public inventario buscarinventario(inventario i) {
        return inventariodao.findById(i.getCodigo()).orElse(null);
    }
    
}
