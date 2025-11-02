/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.List;
import lombok.*;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class proveedor implements Serializable{
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo_proveedor")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotNull(message = "Debe digitar el Nit")
    private Integer nit;
    
    @NotNull(message = "Debe digitar el digitoverificacion")
    private Integer digitoverificacion;
   
//    @NotEmpty(message = "Debe digitar el telefono")
    @Pattern(regexp = "\\d{10}", message = "El teléfono debe tener 10 dígitos.")
    private String telefono;
    
    @NotEmpty(message = "Debe digitar la razonsocial")
    private String razonsocial;
    
    @NotEmpty(message = "Debe digitar la direccion")
    private String direccion;
    
    @NotEmpty(message = "Debe digitar el correo")
    private String correo;
    
    @ToString.Exclude
    @OneToMany(mappedBy = "proveedor",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<equipo_proveedor> equipoproveedor;
    
    
    
}
