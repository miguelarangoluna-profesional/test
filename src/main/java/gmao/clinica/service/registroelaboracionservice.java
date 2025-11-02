/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.registroelaboracion;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface registroelaboracionservice {
    public List<registroelaboracion> listaregistroelaboracion();
    
    public void guardarregistroelaboracion (registroelaboracion re);
    
    public void eliminarregistroelaboracion(registroelaboracion re);
    
    public registroelaboracion buscarregistroelaboracion(registroelaboracion re);
}
