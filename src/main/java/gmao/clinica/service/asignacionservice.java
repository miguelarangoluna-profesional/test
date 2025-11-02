/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.asignacion;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface asignacionservice {
    public List<asignacion> listaasignacion();
    
    public void guardarasignacion(asignacion a);
    
    public void eliminarasignacion(asignacion a);
    
    public asignacion buscarasignacion(asignacion a);
    
}
