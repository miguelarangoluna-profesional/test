/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.registrafecha;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */

public interface registrafechaservice  {
    public List<registrafecha> listarfecha();
    
    public void guardarfecha(registrafecha rf);
    
    public void eliminarfecha(registrafecha rf);
    
    public registrafecha buscarfecha(registrafecha rf);
}
