/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.responsable;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface responsableservice {
    public List<responsable> listaresponsable();
    
    public void guardaresponsable(responsable r);
    
    public void eliminaresponsable(responsable r);
    
    public responsable encuentraresponsable( responsable r);
}
