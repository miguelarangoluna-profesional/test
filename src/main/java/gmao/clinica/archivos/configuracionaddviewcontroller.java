package gmao.clinica.archivos;

import java.util.Locale;
import org.springframework.boot.autoconfigure.web.WebProperties.LocaleResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;




@Configuration
//@EnableWebMvc // Se deja comentada ya que no presenta los acabados por los estilos en css y boostrap
public class configuracionaddviewcontroller implements WebMvcConfigurer{

    @Override
    public void addViewControllers(ViewControllerRegistry registro) {
        registro.addViewController("/pruebaaddviewcontroller").setViewName("periodicidad/ventanaprueba");
        registro.addViewController("/validacionsec").setViewName("prueba/ventanaprueba");
//        registro.addViewController("/login");
//        registro.addViewController("/errores/403").setViewName("/errores/403");
    }
    
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/imagenesexterna/**")
                .addResourceLocations("file:/Users/miguelarcadioarangoluna/Documents/upload/CARPETA/");
    }
    
    
    @Bean
    public SessionLocaleResolver localresolver(){
        SessionLocaleResolver slr = new SessionLocaleResolver();
        slr.setDefaultLocale(Locale.US);
        return slr;
    }
    
    
}
