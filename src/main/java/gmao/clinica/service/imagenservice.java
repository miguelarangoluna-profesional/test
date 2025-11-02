/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.imagenes;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface imagenservice {
    public List<imagenes> listaimagenes();
    
    public void guardarimagen(imagenes i);
    
    public void eliminarimagen(imagenes i);
    
    public imagenes buscarimagen(imagenes i);
}
