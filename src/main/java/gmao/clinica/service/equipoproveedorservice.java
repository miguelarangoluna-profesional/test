/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.equipo_proveedor;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface equipoproveedorservice {
    public List<equipo_proveedor> Listarequipoproveedor();
    
    public void guardarequipoproveedor (equipo_proveedor ep);
    
    public void eliminarequipoproveedor (equipo_proveedor ep);
    
    public equipo_proveedor buscarequipoproveedor (equipo_proveedor ep);
    
    public Long listadeequiposproveedor();
}
