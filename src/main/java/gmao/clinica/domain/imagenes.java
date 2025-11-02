package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.*;

@Entity
@Data
public class imagenes implements Serializable {
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String nombreimagen;
    
    private String ruta;
    
    private String patch;
    
    
    @JoinColumn(name = "cod_equipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private equipo equipoimagen;
    
}
