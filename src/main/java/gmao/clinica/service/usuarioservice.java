/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.domain.Usuario;
import java.util.List;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface usuarioservice {
   
    public List<Usuario> listausuario();
    
    public void guardarusuario(Usuario us);
    
    public void eliminarusuario (Usuario us);
    
    public Usuario encontrarusuario(Usuario us);
}
