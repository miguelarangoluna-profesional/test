package test;

import gmao.clinica.clasespruebas.frecuenciaperiodicidad;
import gmao.clinica.clasespruebas.mesescondias;




public class test2 {
    
    public static void main(String[] args) {
        System.out.println("el mes de "+mesescondias.ABRIL+" "
                + "tiene "+mesescondias.ABRIL.getMes()+" días");
        System.out.println("el periodo es: "+frecuenciaperiodicidad.MENSUAL);
        System.out.println("y tiene: "+frecuenciaperiodicidad.MENSUAL.getPeriodo());
        
        for(frecuenciaperiodicidad fp : frecuenciaperiodicidad.values()){
            System.out.println("los periodos son: "+fp.getPeriodo());
        }
        String resultado = "a".equals("a")?"cierto":"no es igual";
        System.out.println("El resultado es: "+resultado);
    }
}
