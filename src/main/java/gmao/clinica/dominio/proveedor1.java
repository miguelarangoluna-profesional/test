package gmao.clinica.dominio;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;
import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;

@Entity
@Data
@Inheritance(strategy = InheritanceType.JOINED)
public class proveedor1 implements Serializable{
    private static final long serialversionUID=1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty(message = "no debe estar vacio este campo")
    private String razonsocial;
    
    private String fechacreacion;
    
    private String correo;
    
    
    @JoinColumn(name = "cod_equipo1",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private equipo1 equiproveedor;
}
