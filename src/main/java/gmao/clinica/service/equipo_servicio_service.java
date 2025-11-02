package gmao.clinica.service;

import gmao.clinica.domain.equipo_servicio;
import java.util.List;


public interface equipo_servicio_service {
    public List<equipo_servicio> listarequipos_servicios();
    
    public void guardar_equipo_servicio(equipo_servicio es);
    
    public void eliminar_equipo_servicio(equipo_servicio es);
    
    public equipo_servicio buscar_equipo_servicio (equipo_servicio es);
    
    public Long lista_count_equipo_servicio();
}
