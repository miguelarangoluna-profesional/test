/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.inventario;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface inventarioservice {
    
    public List<inventario> listarinventario();
    
    public void guardarinventario (inventario i);
    
    public void eliminarinventario (inventario i);
    
    public inventario buscarinventario(inventario i);
}
