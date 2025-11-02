package gmao.clinica.dao;

import gmao.clinica.domain.ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author miguelarcadioarangoluna
 */
public interface ubicacionDAO extends JpaRepository<ubicacion, Integer> {
    
}
