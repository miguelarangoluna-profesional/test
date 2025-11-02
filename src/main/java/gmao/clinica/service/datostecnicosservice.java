/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.datostecnicos;
import gmao.clinica.domain.equipo;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface datostecnicosservice {
    
    public List<datostecnicos> listadatostecnicos();
    
    public void guardardatostecnicos (datostecnicos dt);
    
    public void eliminardatostecnicos (datostecnicos dt);
    
    public datostecnicos buscardatotecnico(datostecnicos dt);
    
    public List<equipo> listadatostecnicosequipos();//aqui se agrega esta linea
    
}
