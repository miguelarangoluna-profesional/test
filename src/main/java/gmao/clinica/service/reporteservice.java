/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.reporte;
import java.util.List;




public interface reporteservice {
    
    public List<reporte> listareporte();
    
    public void guardareporte (reporte r);
    
    public void guardareportecompleto(List<reporte> r);
    
    public void eliminareporte(reporte r);
    
    public reporte buscareporte(reporte r);
    
    
}
