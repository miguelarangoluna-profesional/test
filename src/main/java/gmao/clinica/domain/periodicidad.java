package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;
import lombok.*;

@Entity
@Data
public class periodicidad implements Serializable {

    private static final long serialversionUID = 1l;

    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    @NotEmpty(message = "Este campo debe tener una fecha")
    private String descripcionperiodicidad;

    private String fecharegistro;

    
    @NotEmpty(message = "Este campo debe ir diligenciado")
    private String periodofrecuencia;


}
