package gmao.clinica.web;

import gmao.clinica.domain.caracteristicasfisicas;
import gmao.clinica.domain.clasepruebaquery;
import gmao.clinica.domain.equipo;
import gmao.clinica.service.caracteristicasfisicasservice;
import gmao.clinica.service.clasepruebaqueryservice;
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

@Controller
@Slf4j
public class controladorcaracteristicasfisicasequipos {
    
    @Autowired
    private caracteristicasfisicasservice caracservice;
    
    @Autowired
    private equiposervice equiservice;
    
    @Autowired
    private clasepruebaqueryservice clasepruebaservice;
    
    @GetMapping("/ventanacaracteristicasfisicas")
    public String ventanacaracteristicas(){
        return "redirect:/listacaracteristicasfisicas";
    }
    
    @GetMapping("/listacaracteristicasfisicas")
    public String listacaracteristicasfisicas(Model modelo){
        var listacafi = caracservice.listacarasteristicasfisicas();
        modelo.addAttribute("listacafi", listacafi);
        return "caracteristicaequipo/listarcaracteristicasfisicas";
    }
    
    @GetMapping("/agregarcaracteristicasfisicas")
    public String addcaracteristicasfisicas(caracteristicasfisicas cf,Model modelo){
        var listequipo = equiservice.listarequipo();
        modelo.addAttribute("listaequipo", listequipo);
        return "caracteristicaequipo/formulariocaracteristicasfisicas";
    }
    
    @PostMapping("/guardarcaracteristicasfisicasequipo")
    public String addcaracteristicasequipo(@Valid caracteristicasfisicas cf,Errors errores,@RequestParam("seleccionequipo") String codigoequipo ,Model modelo){
        if(errores.hasErrors()){
            return "caracteristicaequipo/formulariocaracteristicasfisicas";
        }
        
        caracservice.guardarcaracteristicasfisicas(cf);
        Integer codigo = Integer.valueOf(codigoequipo);
        equipo e = new equipo ();
        e.setCodigo(codigo);
        e = equiservice.buscararequipo(e);
        cf.setEquipocaracteristicasfisicas(e);
        System.out.println("caracteristicas antes de guardar: "+cf);
        caracservice.guardarcaracteristicasfisicas(cf);
        System.out.println("caracteristicas despues de guardar: "+cf);
        return "redirect:/listacaracteristicasfisicas";
    }
    
    
    @GetMapping("/editarcaracteristicasequipo/{codigo}")
    public String modificarcaracteristicasequipo(caracteristicasfisicas cf,Model modelo){
        equipo e = new equipo();
        
        e.setCodigo(cf.getCodigo());
        Integer cod = e.getCodigo();
        e= equiservice.buscararequipo(e);
        System.out.println("equipo buscado es: "+e);
        cf = caracservice.buscarcaracteristicasfisicas(cf);
        
//        ////////desde aqui prueba
//        clasepruebaquery cpq = new clasepruebaquery();
//        var prueba = clasepruebaservice.consultaespecial(cod);
//        System.out.println("prueba consulta: "+prueba);
//        
//        /////////hasta aquí /////////////
        modelo.addAttribute("caracteristicasfisicas", cf);
        return "caracteristicaequipo/formulariocaracteristicasfisicas";
    }
    
    @GetMapping("/editarcaracteristicaequiposolovalores/{codigo}")
    public String editarcaracteristicasfisicas(caracteristicasfisicas cf,Model modelo){
        equipo e = new equipo();
        e.setCodigo(cf.getCodigo());
        Integer cod = e.getCodigo();
        e= equiservice.buscararequipo(e);
        System.out.println("equipo buscado es: "+e);
        cf = caracservice.buscarcaracteristicasfisicas(cf);
        modelo.addAttribute("caracteristicasfisicas", cf);
        return "caracteristicaequipo/formularioeditar";
    }
    
    @GetMapping("eliminarcaracteristicasequipo")
    public String eliminar(caracteristicasfisicas cf, Model modelo){
        caracservice.eliminarcaracteristicasfisicas(cf);
        
        System.out.println("eliminar caracterisiticas fisica del equipo");
        return "redirect:/listacaracteristicasfisicas";
    }
    
    @PostMapping("/guardarcaracteristicasfisicasequiposoloeditar")
    public String modificar(@Valid caracteristicasfisicas cf,Errors errores,Model modelo){
        if(errores.hasErrors()){
            return "caracteristicaequipo/formulariocaracteristicasfisicas";
        }
        caracservice.guardarcaracteristicasfisicas(cf);
        equipo e = new equipo ();
        Integer cod = cf.getCodigo();
        e.setCodigo(cod);
        e = equiservice.buscararequipo(e);
        cf.setEquipocaracteristicasfisicas(e);
        System.out.println("caracteristicas antes de guardar: "+cf);
        caracservice.guardarcaracteristicasfisicas(cf);
        System.out.println("caracteristicas despues de guardar: "+cf);
        return "redirect:/listacaracteristicasfisicas";
    }
    
}
