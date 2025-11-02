/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.notificador;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface notificadorservice {
    public List<notificador> listarnotificador();
    
    public void guardarnotificador (notificador noti);
    
    public void eliminarnotificador (notificador noti);
    
    public notificador buscarnotificador(notificador noti);
    
    public void guardarlistanotificador(List<notificador> noti);
    
    public List<Object[]> buscardescripoequipocodigocronogramacodigoequipo(int codigoequipo);
    
    public List<Object[]> estadonotificaciones();
}
