package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class cronograma implements Serializable{
    private static final long SerialverioUID=1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codigo;
    
    @ToString.Exclude
    @JoinColumn(name = "cod_equipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    private equipo equip;
    
    private String fecharegistro;
    
//    @Min(value = 1, message = "Mínimo debe haber uno")
//    @Max(value = 4,message = "Máxino debe tener dos")
    private int recordarme;
    
}
