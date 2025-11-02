/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.uploadfile;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */

public interface uploadfileservice {
    public List<uploadfile> listarchivo();
    
    public void guardarfile (uploadfile uf);
    
    public void eliminar (uploadfile uf);
    
    public uploadfile encontrararchivo (uploadfile uf);
    
}
