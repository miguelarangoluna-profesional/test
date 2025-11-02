package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.Data;

@Entity
@Data
public class asignacion implements Serializable{
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
   
    private String fecha;
    
    @JoinColumn(name = "cod_servicio", referencedColumnName = "codigo")
    @ManyToOne()
    private servicio service;
    
    @JoinColumn(name = "cod_periodo",referencedColumnName = "codigo")
    @ManyToOne()
    private periodicidad frecuencia;
    
    
    
    @JoinColumn(name = "cod_ubicacion",referencedColumnName = "codigo")
    @ManyToOne()
    private ubicacion ubicaciones;
    
    
    
    
}