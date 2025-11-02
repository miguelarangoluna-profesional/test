package test;

import gmao.clinica.domain.equipo;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class test1 {

    public static void main(String[] args) throws ParseException {
        equipo e = new equipo();
//        e.setTipodecorriente("voltaje alterno");
//        e.setDescripcion("prueba");
        System.out.println("el equipo es: " + e);
        String fecha1 = "23/06/2023";
        String fecha2 = "22/06/2024";
        muestra(fecha1, fecha2);
        generadorclavecriptada();
        
    }

    public static void muestra(String fechainicial, String fechafinal) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
        fechas fe = new fechas();
        fe.convertirfecha(fechainicial, fechafinal);
        Date hoy = new Date();
        System.out.println("hoy es :\n " + hoy);
        String f = sdf.format(hoy);
        System.out.println("la fecha es: " + f);
    }
    
    
    
    private static void generadorclavecriptada(){
        BCryptPasswordEncoder clave = new BCryptPasswordEncoder();
        String mensaje = clave.encode("1234");
        System.out.println("la clave generada es: "+mensaje);
    }
    

    /*
package gmao.clinica.web;

import java.util.Locale;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

/**
 *
 * @author miguelarcadioarangoluna
     */
 /*
@Configuration
public class webconfig implements WebMvcConfigurer{
    
    @Bean
    public LocaleResolver localresolver(){
        var slr = new SessionLocaleResolver();
        slr.setDefaultLocale(Locale.ENGLISH);
        return slr;
    }
    
    
    @Bean
    public LocaleChangeInterceptor localechangeInterceptor(){
        var lci = new LocaleChangeInterceptor();
        lci.setParamName("lang");
        return lci;
    }
    
    @Override
    public void addInterceptors(InterceptorRegistry registro){
        registro.addInterceptor(localechangeInterceptor());
    }
    
    //registro.addViewController("/").setViewName("index");
    @Override
    public void addViewControllers(ViewControllerRegistry registro){
        registro.addViewController("/").setViewName("principal/index");
        registro.addViewController("/login");
        registro.addViewController("/errores/403").setViewName("/errores/403");
    }
    
}
     */
}
