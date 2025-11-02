package gmao.clinica.web;

import gmao.clinica.domain.cronograma;
import gmao.clinica.domain.relacioncronosist;
import gmao.clinica.domain.sistema;
import gmao.clinica.service.cronogramaservice;
import gmao.clinica.service.relacioncronosistService;
import gmao.clinica.service.sistemaservice;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;





@Controller
@Slf4j
public class controlador_rcs {
    
    
    @Autowired
    private relacioncronosistService rcs;
    
    @Autowired
    private cronogramaservice cronoservice;
    
    @Autowired
    private sistemaservice sistemservice;
    
    
    @GetMapping("/relacioncronogr")
    public String ventanacronogramasistema(relacioncronosist ercs, Model modelo){
        return "redirect:/";
    }
    
    @GetMapping("/listarelacioncronogramasistema")
    public String relacionCronograService (Model modelo){
        var listarelacioncronogramasistema = rcs.listarcronosistema();
        modelo.addAttribute("listacronosistema", listarelacioncronogramasistema);
        return "rcs/listarcs";
    }
    
    @GetMapping("/ventanarelacioncronogramasistema")
    public String ventanacronsistema(){
        return "redirect:/listarelacioncronogramasistema";
    }
    
    @GetMapping("/agregarsistemaacronograma")
    public String agregarsistemaalcronograma(relacioncronosist ercs,Model modelo){
        var listacronograma = cronoservice.listarcronograma();
        var listasistema = sistemservice.listasistema();
        modelo.addAttribute("listacronograma", listacronograma);
        modelo.addAttribute("listasistema", listasistema);
        return "rcs/formulariorcs";
    }
    
    @PostMapping("/guardarcronogramasistema")
    public String guardarcs(relacioncronosist ercs,
            @RequestParam("selectcronograma") String selectcronograma,
            @RequestParam("selectsistema") String selectsistema){
        rcs.listarcronosistema();
        cronograma c = new cronograma();
        sistema s = new sistema();
        int codigocronograma = Integer.parseInt(selectcronograma);
        c.setCodigo(codigocronograma);
        c = cronoservice.buscarcronograma(c);
        
        int codigosistema = Integer.parseInt(selectsistema);
        s.setCodigo(codigosistema);
        s = sistemservice.buscarsistema(s);
        ercs.setCronogra(c);
        ercs.setSisteema(s);
        rcs.guardarcronogramasistema(ercs);
        return "redirect:/listarelacioncronogramasistema";
    }
    
    
    @GetMapping("/editar_rcs/{codigo}")
    public String editarcronogramasistema(relacioncronosist ercs, Model modelo){
        System.out.println("Se editará la siguiente tabla pero el codigo es: "+ercs);
        var lista = rcs.listarelacioncronogramasistema();
        ercs = rcs.buscarcronogramasistema(ercs);
        var entidad = ercs;
        int cod_entidad=  entidad.getSisteema().getCodigo();
        int cod_entidad_cronograma= entidad.getCronogra().getCodigo();
        int cod_entidad_sistema= entidad.getCodigo();
        
        System.out.println("la entidad tiene: \n Codigo: "
                +cod_entidad +"\n Codigo cronograma: "
                +cod_entidad_cronograma+"\n Codigo sistema+ "
                +cod_entidad_sistema);
        log.info("mensaje: "+entidad);
        modelo.addAttribute("lista", entidad);
        return "prueba/listaventana";
    }
    
    @GetMapping("/eliminar_rcs")
    public String eliminarcronogramasis(relacioncronosist rcrosis){
        rcs.eliminarcronogramasistema(rcrosis);
        return "redirect:/listarelacioncronogramasistema";
    }
    
}