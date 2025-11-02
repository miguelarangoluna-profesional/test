/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.servicio;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface servicioservice {
    public List<servicio> listarservicio();
    
    public void guardarservicio(servicio s);
    
    public void eliminarservicio (servicio s);
    
    public servicio buscarservicio(servicio s);
}
