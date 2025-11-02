package gmao.clinica.service;

import gmao.clinica.dao.UserRepository;
import gmao.clinica.domain.Rol;
import gmao.clinica.domain.UsuarioPruebaGeneral;
import gmao.clinica.domain.usuarioprueba;
import java.util.ArrayList;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class usuariopruebageneralservice implements UserDetailsService {

    @Autowired
    private UserRepository udao;

    @Bean
    public PasswordEncoder passwordencoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
       
        UsuarioPruebaGeneral usuario = udao.findByUsername(username);
        var rol = new ArrayList<GrantedAuthority>();
        for (Rol roles : usuario.getRol_usuariopruebageneral()) {
            rol.add(new SimpleGrantedAuthority(roles.getNamerol()));
        }
        return new User(usuario.getUsername(), usuario.getPassword(), rol);
    }

}
