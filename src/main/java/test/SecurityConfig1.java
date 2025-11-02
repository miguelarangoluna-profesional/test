package test;

import gmao.clinica.web.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.SecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Configuration
public class SecurityConfig1{
    
    @Bean
    public PasswordEncoder passwordencoder(){
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public SecurityConfigurerAdapter securityconfigureradapter(){
        return new SecurityConfigurerAdapter() {};
    }
}
