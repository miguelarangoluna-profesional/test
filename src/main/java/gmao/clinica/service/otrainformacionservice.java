/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.otra_informacion;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface otrainformacionservice {
    public List<otra_informacion> listarotrainformacion();
    
    public void guardarotrainformacion(otra_informacion oi);
    
    public void eliminarotrainformacion(otra_informacion oi);
    
    public otra_informacion buscarotrainformacion(otra_informacion oi);
}
