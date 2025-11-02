/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gmao.clinica.dao;

import gmao.clinica.domain.UsuarioPruebaGeneral;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface UserRepository extends JpaRepository<UsuarioPruebaGeneral, Integer> {
//    Optional<UsuarioPruebaGeneral> findByUsername1 (String username);
    UsuarioPruebaGeneral findByUsername(String usuario);
    
}

