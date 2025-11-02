package gmao.clinica.archivos;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Configuration
public class configuracionarchivos implements WebMvcConfigurer{

    /*
    Este metodo realiza la accion de guardar la ruta para los archivos
    
    */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        WebMvcConfigurer.super.addResourceHandlers(registry); 
        registry.addResourceHandler("/upload/**").addResourceLocations("file:/Users/miguelarcadioarangoluna/Documents/upload/");
    }
    
    
}
