package test;

import gmao.clinica.web.*;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Configuration
public class Securityconfiguration1 {
    
    @Bean
    public SecurityFilterChain filterchain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((authz)-> authz.anyRequest()
                .authenticated())
                .httpBasic(withDefaults());
        return http.build();
    }
    
    
    
}
