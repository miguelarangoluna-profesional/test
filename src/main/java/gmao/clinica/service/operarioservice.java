/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.operario;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface operarioservice {
    public List<operario> listaoperarios();
    
    public void guardaroperario (operario o);
    
    public void eliminaroperario (operario o);
    
    public operario buscaroperario (operario o);
    
    
}
