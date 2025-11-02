package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class servicio implements Serializable {

    private static final long SerialversionUID = 1l;

    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    @NotEmpty(message = "Debe registrar el campo de servicio")
    private String tiposervicio;

    private String fecharegistroservicio;

    
    @ToString.Exclude
    @OneToMany(mappedBy = "relacionservicio")
    private List<equipo> listaequipo;
    
    
    
    

}
