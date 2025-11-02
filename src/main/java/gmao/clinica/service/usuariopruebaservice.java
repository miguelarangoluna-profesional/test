/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.usuariopruebaDAO;
import gmao.clinica.domain.Rol;
import gmao.clinica.domain.usuarioprueba;
import java.util.ArrayList;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 *
 * @author miguelarcadioarangoluna
 */
//@Service("userDetailsService")
@Service //si falla quita esta linea y deja la anterior @Service("userDetailsService")
@Slf4j
public class usuariopruebaservice {//implements UserDetailsService {

//    @Autowired
//    private usuariopruebaDAO userdao;
//    
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        usuarioprueba user = userdao.findByUsername(username);
//        log.info("mensaje "+user);
//        if(user==null){
//            throw new UsernameNotFoundException(username);
//        }
//        var roles = new ArrayList<GrantedAuthority>();
//        for(Rol rol:user.getRol_usuarioprueba()){
//            roles.add(new SimpleGrantedAuthority(rol.getNamerol()));
//        }
//        log.info("mensaje desde la clase usuariopruebaservice "+user);
//        return new User(user.getUsername(),user.getClave(),roles);
//    }
    
}
