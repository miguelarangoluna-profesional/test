package gmao.clinica.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
//import java.util.Date;
import java.util.List;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
//@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
public class equipo implements Serializable {

    private static final long serialversioUID = 1l;

    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    @NotEmpty(message = "No puede estar vacio el campo descripcion")
    private String descripcion;

    @NotEmpty(message = "No puede estar vacio el campo marca")
    private String marca;

    @NotEmpty(message = "No puede estar vacio el campo modelo")
    private String modelo;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "No puede estar vacio el campo fecha")
    private LocalDate fecha;
//    private Date fecha;
    //private String fecha

    @NotEmpty(message = "No puede estar vacio el campo clasificacion")
    private String clasificacion;

    private String inventario;

    private String serie;

    private String registroinvima;

    private String subgrupo;

    private String ubicacion;

    private String ordencompra;
    
    @Column(name="estadoreporte",columnDefinition = "boolean default false")
    private boolean estadoreporte;
    
    @Column(name="estadocronograma",columnDefinition = "boolean default false")
    private boolean estadocronograma;
    
    @Column(name = "estado", columnDefinition = "varchar(255) default 'no asignado'")
    private String estado;
    
    @JoinColumn(name = "cod_servicio",referencedColumnName = "codigo")
    @ManyToOne(fetch = FetchType.EAGER)
    private servicio relacionservicio;
    
    //    @OneToMany(mappedBy = "equipo",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @ToString.Exclude //aqui esta modificacion
    @OneToMany(mappedBy = "equipo", cascade = {CascadeType.ALL, CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    private List<equipo_proveedor> equiposproveedor;

    @ToString.Exclude
    @OneToMany(mappedBy = "equipoinventario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<inventario> listainventario;

    @ToString.Exclude
    @OneToMany(mappedBy = "equipocompra", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<compra> listacompra;

    @ToString.Exclude
    @OneToMany(mappedBy = "equiposdt", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<datostecnicos> listadatostecnicos;

    @ToString.Exclude
    @OneToMany(mappedBy = "equipocaracteristicasfisicas", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<caracteristicasfisicas> listacarateristicasfisicas;

    @ToString.Exclude
    @OneToMany(mappedBy = "accesoriosequipo", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<accesorios> listaaccesorios;

    @ToString.Exclude
    @OneToMany(mappedBy = "registroelaboracionequipo", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<registroelaboracion> listaelaboracion;

    @ToString.Exclude
    @OneToMany(mappedBy = "manualequipos", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<manuales> listamanualesequipos;

    @ToString.Exclude
    @OneToMany(mappedBy = "garantiaequipo", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<garantia> listagarantiaequipos;

    @ToString.Exclude
    @OneToMany(mappedBy = "listaequipo", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<uploadfile> listauploadequipos;

    @ToString.Exclude
    @OneToMany(mappedBy = "equi", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<mantopreventivo> listamantenimientopreventivoequipo;

//    @ToString.Exclude
//    @OneToMany(mappedBy = "equip")
//    private List<equipoperiodicidad> listaequipoperiodicidad;
//@OneToMany(mappedBy = "equip")
    @ToString.Exclude
    @OneToMany(mappedBy = "equip",cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    private List<cronograma> listacronograma;

//    @ToString.Exclude
//    @OneToMany(mappedBy = "equip", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
//    @ToString.Exclude
//    @OneToMany(mappedBy = "equip")
//    private List<equipo_servicio> listaequiposervicio;

    @ToString.Exclude
    @OneToMany(mappedBy = "equipoimagen", cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    private List<imagenes> listaequipoimagenes;
    
    
    @ToString.Exclude
    @OneToMany(mappedBy = "equip",cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    private List<notificador> listanotificador;
    
    
}
