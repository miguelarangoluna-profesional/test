/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.relacioncronosist;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface relacioncronosistService {
    public List<relacioncronosist> listarcronosistema();
    
    public void guardarcronogramasistema (relacioncronosist rcs);
    
    public void eliminarcronogramasistema (relacioncronosist rcs);
    
    public relacioncronosist buscarcronogramasistema (relacioncronosist rcs);
    
    public List<Object[]> listarelacioncronogramasistema();
}
