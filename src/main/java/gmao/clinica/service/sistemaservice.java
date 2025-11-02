package gmao.clinica.service;

import gmao.clinica.domain.sistema;
import java.util.List;

public interface sistemaservice {
    public List<sistema> listasistema();
    
    public void guardarsistema(sistema s);
    
    public void eliminarsistema(sistema s);
    
    public sistema buscarsistema( sistema s);
    
    public List<Object[]> findactividadsistema();
    
    public List<Object[]> buscaractividadyserviciosistema();
    
}
