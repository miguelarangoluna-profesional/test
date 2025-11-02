/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.manuales;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface manualesservice {
    
    public List<manuales> listamanuales();
    
    public void guardarmanuales (manuales mn);
    
    public void eliminarmanuales (manuales mn);
    
    public manuales buscarmanuales(manuales mn);
    
    
}
