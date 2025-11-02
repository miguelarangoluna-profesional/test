package gmao.clinica.clasespruebas;


public enum frecuenciaperiodicidad {
    
    ANUAL(12),
    SEMESTRAL(6),
    CUATRIMESTRAL(4),
    TRIMESTRAL(3),
    BIMESTRAL(2),
    MENSUAL(1);
     
    public final int periodo;

    frecuenciaperiodicidad(int p) {
        this.periodo = p;
    }

    public int getPeriodo() {
        return this.periodo;
    }
    
}
