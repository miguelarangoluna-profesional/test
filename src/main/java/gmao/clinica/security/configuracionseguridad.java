/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.security;

import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class configuracionseguridad {
    
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .authorizeHttpRequests(authorize -> authorize
//                .requestMatchers("/servicio/listaservicio/**").hasAnyAuthority("ROLE_admin")
//                .requestMatchers("/Roles/listarol/**").hasAnyRole("supervisor", "admin")
//                .requestMatchers("/", "/public/**").permitAll()
//                .anyRequest().authenticated()
//                )
//                .formLogin(withDefaults());
//        log.info("estas en la clase de configuracionseguridad");
//        System.out.println(http.toString());
//        return http.build();
//    }
//////    @Bean
//////    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//////        http
//////                .authorizeHttpRequests(authorize -> authorize
//////                .requestMatchers("/servicio/listaservicio/**").hasAnyAuthority("ROLE_admin")
//////                .requestMatchers("/Roles/listarol/**").hasAnyRole("supervisor", "admin")
//////                .requestMatchers("/", "/**").permitAll()
//////                .anyRequest().authenticated()
//////                )
//////                .formLogin(withDefaults());
//////        log.info("estas en la clase de configuracionseguridad");
//////        System.out.println(http.toString());
//////        return http.build();
//////    }
}
