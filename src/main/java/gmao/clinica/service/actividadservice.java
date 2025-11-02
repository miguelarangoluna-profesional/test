/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.actividad;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface actividadservice {
    public List<actividad> listaractividad();
    
    public void guardaractividad (actividad a);
    
    public void eliminaractividad (actividad a);
    
    public actividad buscaractividad (actividad a);
    
}
