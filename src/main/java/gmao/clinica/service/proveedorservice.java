/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.proveedor;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface proveedorservice{
    public List<proveedor> listaproveedor();
    
    public void guardarproveedor(proveedor p);
    
    public void eliminarproveedor(proveedor p);
    
    public proveedor buscarproveedor(proveedor p);
    
}
