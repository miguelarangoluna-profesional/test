/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.ubicacion;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface ubicacionservice {
    public List<ubicacion> listaubicacion();
    
    public void guardarubicacion(ubicacion u);
    
    public void eliminarubicacion ( ubicacion u);
    
    public ubicacion buscarubicacion(ubicacion u);
}
