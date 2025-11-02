package gmao.clinica.clasespruebas;

public enum mesescondias {
    ENERO(1),
    FEBRERO(2),
    MARZO(3),
    ABRIL(4),
    MAYO(5),
    JUNIO(6),
    JULIO(7),
    AGOSTO(8),
    SEPTIEMBRE(9),
    OCTUBRE(10),
    NOVIEMBRE(11),
    DICIEMBRE(12);
    
    private final int mes;
    mesescondias(int m) {
        this.mes = m;
    }
    public int getMes() {
        return this.mes;
    }
}
