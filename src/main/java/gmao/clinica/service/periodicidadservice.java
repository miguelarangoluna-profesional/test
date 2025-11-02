/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.periodicidad;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface periodicidadservice  {
    public List<periodicidad> listaperiodicidad();
    public void guardarperiodicidad (periodicidad p);
    public void eliminarperiodicidad (periodicidad p);
    public periodicidad buscarperiodicidad(periodicidad p);
}
