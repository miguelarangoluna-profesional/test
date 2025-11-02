package gmao.clinica.dominio;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class equipo1 implements Serializable {
    private static final long serialversioUID = 1l;

    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    private String nombre;
    
    private String descripcion;
    
    private String estado;
    
    private String inventario;

    private String fechaingreso;
    
    private String ordencompra;
    
    @OneToMany(mappedBy = "equiproveedor",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<proveedor1> listaequip1;
    
}
