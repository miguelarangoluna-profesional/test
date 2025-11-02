package gmao.clinica.metodos;

public enum periodofrecuencia {
    
    ANUAL(12),
    SEMESTRAL(6),
    CUATRIMESTRAL(4),
    TRIMESTRAL(3),
    BIMESTRAL(2),
    MENSUAL(1);
    
    private final int cantidad;

    private periodofrecuencia(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getCantidad() {
        return cantidad;
    }
    
    
    
    
    
}
