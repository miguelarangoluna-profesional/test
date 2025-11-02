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

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class datostecnicos implements Serializable {
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigo_datostecnicos")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @NotEmpty(message = "Debe digitar la descripcion")
    private String voltaje;
    
    @NotNull(message = "Debe digitar el corriente")
    private Double corriente;
    
    
    @NotNull(message = "Debe digitar el frecuencia")
    private Double frecuencia;
    
    
    private Double peso;
    
    private Double revolucionesporminutos;
    
    
    @JoinColumn(name = "cod_equipo",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.ALL)
    private equipo equiposdt;
    
    @ToString.Exclude
    @OneToMany(mappedBy = "datostecnicos",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<otra_informacion> otrainformacion;
    
    
    
}
