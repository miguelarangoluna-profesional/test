package gmao.clinica.dao;

import gmao.clinica.domain.reporte;
import org.springframework.data.jpa.repository.JpaRepository;


public interface reporteDAO extends JpaRepository<reporte, Integer> {
    
}
