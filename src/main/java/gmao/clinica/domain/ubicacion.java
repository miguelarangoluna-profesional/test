package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.Data;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class ubicacion implements Serializable{
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String descripcion;
    
    private String fecharegistro;
}
