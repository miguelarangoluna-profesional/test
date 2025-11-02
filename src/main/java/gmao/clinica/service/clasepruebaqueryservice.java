/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.clasepruebaquery;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */

public interface clasepruebaqueryservice {
    
    public List<clasepruebaquery> listaclasepruebaqueryservice ();
    
    public List<clasepruebaquery> consultaespecial(Integer codigo);
    
    public void guardar(clasepruebaquery cp);
    
    public void eliminar (clasepruebaquery cp);
    
    public clasepruebaquery encontrarclasepruebaquery (clasepruebaquery cp);
    
    
}
