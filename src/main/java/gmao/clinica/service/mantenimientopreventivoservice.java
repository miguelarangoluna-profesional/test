/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.mantenimientopreventivo;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface mantenimientopreventivoservice {

    public List<mantenimientopreventivo> listarmantenimientopreventivo();

    public void guardarmantenimientopreventivo(mantenimientopreventivo mp);

    public void eliminarmantenimientopreventivo(mantenimientopreventivo mp);

    public mantenimientopreventivo buscarmantenimientopreventivo(mantenimientopreventivo mp);

    public List<Object[]> findEquipoCodigo(Integer codigo);
    
    public List<Object[]> findmantenimientopreventivo(Integer codigo, String fechareporte);
    
    public List<Object[]> findencuentraubicacion(int codigo,String frecuencia);
    
    public List<Object[]> findconsultaespecial();
}
