package gmao.clinica.web;

import gmao.clinica.dao.proveedorDAO;
import gmao.clinica.service.equipoproveedorservice;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.proveedorservice;
import java.util.concurrent.TimeUnit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Controller
@Slf4j
public class controlador {

    @Autowired
    private equipoproveedorservice equiposervi;

    @Autowired
    private equiposervice equiposservice;

    @Autowired
    private proveedorservice proveedorservi;

    @Autowired
    private proveedorDAO proveedordao;

    @GetMapping("/")
//    public String inicio(Model modelo,@AuthenticationPrincipal User user){
    public String inicio(Model modelo, Authentication user) {
//    public String inicio(Model modelo) {
        log.info("Estamos en el controlador principal: " + user);
        log.info("Usuario autenticado: "+user.getName());
        log.info(("Rol del usuario: "+user.getAuthorities()));
        var listaequipo = equiposervi.Listarequipoproveedor();
        var contar = equiposservice.contadorequipos();
        var proveedores = proveedordao.count();
        var listaequipoproveedor = equiposervi.listadeequiposproveedor();
        modelo.addAttribute("contadorequipos", contar);
        modelo.addAttribute("listaequipoproveedor", listaequipoproveedor);
        modelo.addAttribute("listaproveedores", proveedores);
        modelo.addAttribute("equipoproveedor", listaequipo);
        return "principal/index2";
    }
    
//    @Scheduled(fixedDelay = 1,timeUnit = TimeUnit.SECONDS)
//    public void notificaciones() throws InterruptedException{
//        Thread.sleep(2000);
//        System.out.println("Envio de notificaciones");
//    }

    @GetMapping("/indexgeneral")
    public String indexgeneralprueba() {
        return "principal/indexgeneral";
    }

}
