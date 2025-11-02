package gmao.clinica.service;

import gmao.clinica.domain.caracteristicasfisicas;
import java.util.List;

public interface caracteristicasfisicasservice {
    
    public List<caracteristicasfisicas> listacarasteristicasfisicas();
    
    public void eliminarcaracteristicasfisicas(caracteristicasfisicas cf);
    
    public void guardarcaracteristicasfisicas(caracteristicasfisicas cf);
    
    public caracteristicasfisicas buscarcaracteristicasfisicas(caracteristicasfisicas cf);
    
    
}
