package gmao.clinica.web;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.thymeleaf.exceptions.TemplateInputException;
import org.thymeleaf.exceptions.TemplateProcessingException;

/**
 *
 * @author miguelarcadioarangoluna
 */
@ControllerAdvice
public class GloblaExceptionHandler {

    
    @ExceptionHandler(Exception.class)
    public String handleGeneralException(Exception ex, Model modelo){
        modelo.addAttribute("errormensaje", "¡¡¡¡¡Ocurrio un error inesperado!!!!:\n "+ex.getMessage());
        return "errores/error";
    }
    
    
    @ExceptionHandler(NoHandlerFoundException.class)
    public String handleNotFound(NoHandlerFoundException ex, Model modelo){
        modelo.addAttribute("errormensaje", "La página que buscas no existe."+ex.getMessage());
        return "errores/error";
    }
    
    
    @ExceptionHandler(TemplateInputException.class)
    public String handleTemplateInputException(TemplateInputException ex, Model modelo){
        modelo.addAttribute("errormensaje","Ocurrió un error al cargar la página. Por favor, verifica la configuración de la plantilla.");
        modelo.addAttribute("details", ex.getMessage());
        return "errores/error";
    }
    
    @ExceptionHandler(TemplateProcessingException.class)
    public String handleTemplateProcessingException(TemplateProcessingException ex, Model model) {
        model.addAttribute("errormensaje", "Error al procesar la plantilla.");
        model.addAttribute("details", ex.getMessage());
        return "errores/error"; 
    }

    
}