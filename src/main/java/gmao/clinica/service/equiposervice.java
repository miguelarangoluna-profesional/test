/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.equipo;
import java.util.List;


/**
 *
 * @author miguelarcadioarangoluna
 */
public interface equiposervice{
    
    public List<equipo> listarequipo();
    
    public void guardarequipo(equipo e);
    
    public void eliminarequipo(equipo e);
    
    public equipo buscararequipo(equipo e);
    
    public Long contadorequipos();
    
    // la prueba inicia aquí
    public List<Object[]> findEquiposByTipoServicio(String tiposervicio);
    
    public List<Object[]> findConsultaespecial1();
}
