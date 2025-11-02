package gmao.clinica.metodos;

import test.*;
import java.security.SecureRandom;

/**
 *
 * @author miguelarcadioarangoluna
 */
public class generadordenombre1 {

    private static final String CARACTERES = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int TAMANO = 10;
    private static final SecureRandom random = new SecureRandom();
    
    public String unirnombre(String nombre, String extension){
        String n=nombre;
        String p = ".";
        String e=extension;
        String nombrenuevo = nombre.concat(".").concat(extension);
        String nuevonombrefigura = n.concat(p).concat(e);
        System.out.println("el mensaje unido es: "+nuevonombrefigura);
        return nuevonombrefigura;
    }
    
    public String hallarextensionnombre(String nombreimagen) {
        String str = nombreimagen;
        String[] name = str.split("\\.");
        System.out.println("tamaño del nombre con puntos: " + name.length);
        String x = name[1];
        int y = name.length - 1;
        x = name[y];
        return x;
    }
    
    public String generarnombreautomatico() {
        StringBuilder sb = new StringBuilder(TAMANO);
        for(int i=0; i<TAMANO;i++){
            int indexRandom= random.nextInt(CARACTERES.length());
            sb.append(CARACTERES.charAt(indexRandom));
        }
        return sb.toString();
    }
    

}
