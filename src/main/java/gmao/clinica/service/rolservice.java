/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.Rol;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface rolservice {
    
    public List<Rol> listarol();
    
    public void guardarol(Rol rol);
    
    public void eliminarol(Rol rol);
    
    public Rol buscarol(Rol rol);
}
