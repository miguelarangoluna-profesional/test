package gmao.clinica.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.*;


@Entity
@Data
public class relacioncronosist implements Serializable{
    private static final long serialversioinuid = 1l;
    
    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    
    @ToString.Exclude
    @JoinColumn(name = "cod_cronograma",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    private cronograma cronogra;
    
    @ToString.Exclude
    @JoinColumn(name = "cod_sistema",referencedColumnName = "codigo")
    @ManyToOne(cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    private sistema sisteema;
    
    
}
