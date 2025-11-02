package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.*;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioPruebaGeneral implements Serializable{
    private static final long SerialversionUID = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
 
    private String username;
    
    private String password;
    
//    private String role;
    
    
    @OneToMany(mappedBy = "usuariopruebageneral", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Rol> rol_usuariopruebageneral;
}
