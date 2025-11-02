/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.web;

import gmao.clinica.domain.Rol;
import gmao.clinica.domain.Usuario;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author miguelarcadioarangoluna
 */
@RestController
@Slf4j
public class controladormetodospracticas {
    
    @RequestMapping(value="eventoA",method = RequestMethod.GET)
    public Usuario enviousuario(){
        Rol r= new Rol();
        r.setCodigo(1234);
        r.setNamerol("ingeniero");
        List<Rol> rol = new ArrayList<>();
        Usuario u = new Usuario();
        r.setUser(u);
        rol.add(r);
        u.setCodigo(1234);
        u.setUsername("miguelarango");
        u.setPassword("12402047");
        u.setRoles(rol);
        return u;
    }
    
    @RequestMapping(value="eventoB")
    public Usuario producto(){
        Usuario u= new Usuario();
        return u;
    }
    
}
