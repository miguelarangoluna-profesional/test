package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.*;

@Entity
@Data
public class notificador implements Serializable {
    private static final long servialversionuid = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String mensaje;
    
    private String fecha;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_equipo",referencedColumnName = "codigo")
    private equipo equip;
    
    
    @Column(name="estado",columnDefinition = "boolean default false")
    private boolean estado;
}
