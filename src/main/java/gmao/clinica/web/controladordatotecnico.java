package gmao.clinica.web;

import gmao.clinica.domain.datostecnicos;
import gmao.clinica.domain.equipo;
import gmao.clinica.service.datostecnicosservice;
import gmao.clinica.service.equiposervice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controladordatotecnico {

    @Autowired
    private datostecnicosservice dtservice;

    @Autowired
    private equiposervice equiservice;

    @GetMapping("/ventanadatotecnico")
    public String ventanadatostecnicos(Model modelo) {
//        var listaequiposdatostecnicos = equiservice.listarequipo();
        var listadatostecnicos = dtservice.listadatostecnicos();
//        var listadatostecnicos = dtservice.listadatostecnicos();
        modelo.addAttribute("datostecnicos", listadatostecnicos);
//        modelo.addAttribute("datostecnicos",listadatostecnicos);
        return "datostecnicos/listadatostecnicos";
    }

    @GetMapping("/listadatotecnico")
    public String listadatotecnicos() {
        return "datostecnicos/listadatostecnicos";
    }

    @GetMapping("/registrardatostecnicosotrovaina")
    public String registrardatostecnicos(datostecnicos dt) {
        return "datostecnicos/formulariodatostecnicos";
    }

    @PostMapping("/guardardatosequipos")
    public String guardardatosequipos(@Valid datostecnicos dt, Errors errores,equipo e) {
        if (errores.hasErrors()) {
            return "datostecnicos/formulariodatostecnicos";
        }
        dtservice.guardardatostecnicos(dt);
        System.out.println("codigo dato tecnico: "+dt.getCodigo());
        System.out.println("codigo equipo: "+e.getCodigo());
        equipo eq = new equipo();
        eq=e;
        eq.setCodigo(e.getCodigo());
        System.out.println("equipos en el metodo guardar antes de la consulta: "+eq);
        eq= equiservice.buscararequipo(eq);
        System.out.println("equipos en el metodo guardar despues de la consulta: "+eq);
        System.out.println("datos tecnicos antes de guardar: "+dt);
        
        System.out.println("datos tecnicos despues de guardar sin equipo: "+dt);
        dt.setEquiposdt(eq);
        System.out.println("datos tecnicos en el metodo guardar antes de la consulta con los equipos: "+dt);
        dtservice.guardardatostecnicos(dt);
        System.out.println("datos tecnicos en el metodo guardar: "+dt);
        return "redirect:/ventanadatotecnico";
    }

    @GetMapping("/registrardatostecnicos/{codigo}")
    public String datostecnicos(equipo e, Model modelo,datostecnicos dt) {
        System.out.println("El codigo del equipo es: "+e.getCodigo());
        System.out.println("La información completa es: "+e);
        e = equiservice.buscararequipo(e);
        System.out.println("Los datos del equipo son: "+e);
        if(e.getListadatostecnicos()== null || e.getListadatostecnicos().isEmpty()){
            System.out.println("No tiene datos tecnicos: "+e.getListadatostecnicos());
            String estado="No tiene informacion";
            modelo.addAttribute("datosequipo",e);
            modelo.addAttribute("estado",estado);
            return "datostecnicos/informaciondatostecnicos";
        }else{
            String estado = "Tiene información";
            System.out.println("tiene datos tecnicos: "+e.getListadatostecnicos());
            modelo.addAttribute("datosequipo",e);
            modelo.addAttribute("estado",estado);
            return "datostecnicos/informaciondatostecnicos";
        }
    }
    
    @GetMapping("/editardatostecnicos/{codigo}")
    public String editardatostecni(datostecnicos dt,Model modelo){
        dt = dtservice.buscardatotecnico(dt);
        modelo.addAttribute("datostecnicos", dt);
        
        return "datostecnicos/formulariodatostecnicos";
    }
    
    @GetMapping("/buscarmensaje")
    public String buscamensaje(equipo e, Model modelo, String codigo,@RequestParam("mensaje") String nombres){
        System.out.println("el mensaje es: "+nombres);
        return "principal/index";
    }
    
    @GetMapping("/begin")
    public String begin(){
        return "principal/index";
    }
    
    @GetMapping("/deletedatos")
    public String elidatotecnico(datostecnicos dt,Model modelo,@RequestParam("codigoequipo") String codequipo){
        equipo e = new equipo();
        e.setCodigo(Integer.parseInt(codequipo));
        e = equiservice.buscararequipo(e);
        dtservice.eliminardatostecnicos(dt);
        System.out.println("La información del equipo es: "+e);
        System.out.println("hola desde el metodo: "+dt.getCodigo());
        System.out.println("los datos tecnicos son: "+dt);
//        dt = dtservice.buscardatotecnico(dt);
        System.out.println("los datos tecnicos son: "+dt);
        modelo.addAttribute("datoequipo", e);
        modelo.addAttribute("datostecnicos", dt);
        return "datostecnicos/informaciondatostecnicos";
    }
    
    @GetMapping("/formulariodatostecnicosequipo/{codigo}")
    public String formulariodatosequipo(datostecnicos dt){
        return "datostecnicos/formulariodatostecnicos";
    }

}
