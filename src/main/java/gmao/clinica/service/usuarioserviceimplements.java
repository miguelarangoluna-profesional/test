/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.usuarioDAO;
//import gmao.clinica.domain.Rol;
import gmao.clinica.domain.Usuario;
//import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class usuarioserviceimplements implements usuarioservice {

    @Autowired
    private usuarioDAO usuariodao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listausuario() {
        return (List<Usuario>) usuariodao.findAll();
    }

    @Override
    @Transactional
    public void guardarusuario(Usuario us) {
        usuariodao.save(us);
    }

    @Override
    @Transactional
    public void eliminarusuario(Usuario us) {
        usuariodao.delete(us);
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario encontrarusuario(Usuario us) {
        return usuariodao.findById(us.getCodigo()).orElse(null);
    }
   
}






/*

 @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuariodao.finByUsername(username);
        if(usuario==null){
//            throws new UsernameNotFoundException(username);
            System.out.println("error en la busqueda");;  
        }
        
        var roles = new ArrayList<GrantedAuthority>();
        
        for(Rol rol:usuario.getRoles()){
            roles.add(new SimpleGrantedAuthority(rol.getNamerol()));
        }
        return new User(usuario.getUsername(),usuario.getPassword(),roles);
    }

*/