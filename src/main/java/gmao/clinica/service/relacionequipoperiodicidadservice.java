/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.equipoperiodicidad;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface relacionequipoperiodicidadservice {
    
    public List<equipoperiodicidad> listaequipoperiodicidad();
    
    public void guardarelacionequipoperiodicidad(equipoperiodicidad ep);
    
    public void eliminarelacionequipoperiodicidad(equipoperiodicidad ep);
    
    public equipoperiodicidad buscarelacionequipoperiodiciad(equipoperiodicidad ep);
}
