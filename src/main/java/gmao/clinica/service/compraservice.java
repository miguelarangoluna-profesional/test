/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.compra;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface compraservice {
    public List<compra> listarcompra();
    
    public void eliminarcompra(compra p);
    
    public void guardarcompra(compra p);
    
    public compra buscarcompra(compra p);
}
