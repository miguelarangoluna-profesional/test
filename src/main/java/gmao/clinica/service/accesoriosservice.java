/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.accesorios;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface accesoriosservice {
    
    public List<accesorios> listaccesorios();
    
    public void guardaraccesorios (accesorios ac);
    
    public void eliminaraccesorios (accesorios ac);
    
    public accesorios buscaraccesorios(accesorios ac);
}
