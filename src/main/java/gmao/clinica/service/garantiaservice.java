/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.garantia;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface garantiaservice {
    
    public List<garantia> listagarantia();
    
    public void guardargarantia (garantia gr);
    
    public void eliminargarantia (garantia gr);
    
    public garantia buscargarantia(garantia gr);
}
