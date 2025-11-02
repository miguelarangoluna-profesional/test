package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Data;
import lombok.ToString;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Entity
@Data
public class mantenimientopreventivo implements Serializable {

    private static final long serialversionUid = 1l;

    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    private String fecharegistro;

    @Column(name = "estadomantenimiento", columnDefinition = "boolean default false")
    private boolean estadodelmantenimiento;

    private String fallareportada;

    private String descripcionservicio;

    private String observaciondespuesdelservicio;

    @Column(name = "rutareporte", columnDefinition = "VARCHAR(255) DEFAULT 'no asignado'")
    private String rutadelreporte;

    //@ManyToOne(cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    @ToString.Exclude
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_cronograma", referencedColumnName = "codigo")
    private cronograma crono;

    //@ManyToOne(cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    @ToString.Exclude
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_operario", referencedColumnName = "codigo")
    private operario oper;

    @ToString.Exclude //quitar si presenta fallas
    //@OneToMany(mappedBy = "mantenimientopreven",cascade = CascadeType.MERGE,fetch = FetchType.LAZY)
    @OneToMany(mappedBy = "mantenimientopreven", fetch = FetchType.EAGER)
    private List<reporte> listamantenimiento;

}
