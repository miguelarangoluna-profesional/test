package gmao.clinica.web;

import gmao.clinica.clasespruebas.frecuenciaperiodicidad;
import gmao.clinica.clasespruebas.mesescondias;
import gmao.clinica.domain.periodicidad;
import gmao.clinica.metodos.periodofrecuencia;
import gmao.clinica.service.periodicidadservice;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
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
public class controladorperiodicidad {

    @Autowired
    private periodicidadservice periodioservice;

    @GetMapping("/listaperiodicidad")
    public String listaperiodicidad(periodicidad p, Model modelo) {
        var listaperiodicidad = periodioservice.listaperiodicidad();
        
//        int per=1;
//        int nummes=4; 
//        List<LocalDate> listafechas = new ArrayList<>();
//        listafechas=VectorFechasLocalDate(per, nummes);
//        System.out.println("listafechas: "+listafechas);
//        modelo.addAttribute("fa", listafechas);
        
        modelo.addAttribute("periodicidad", listaperiodicidad);
        return "periodicidad/listaperiodicidad";
    }

    @GetMapping("/ventanaperiodicidad")
    public String ventanaperiodicidad() {
        return "redirect:/listaperiodicidad";
    }

    @GetMapping("/eliminarperiodo")
    public String deleteperiodo(periodicidad p) {
        periodioservice.eliminarperiodicidad(p);
        return "redirect:/listaperiodicidad";
    }

    @GetMapping("/editarperiodo/{codigo}")
    public String editperiodo(periodicidad p, Model modelo) {
        p = periodioservice.buscarperiodicidad(p);
        modelo.addAttribute("periodicidad", p);
        System.out.println("***** " + p + " ****");
        return "periodicidad/formularioperiodicidad";
    }

    @GetMapping("/agregarperiodicidad")
    public String agregarperiodoequipo(periodicidad p, Model modelo) {
        List<String> listagenero = new ArrayList<>();
        List<String> mescondias = new ArrayList<>();
        for (frecuenciaperiodicidad fp : frecuenciaperiodicidad.values()) {
            listagenero.add(fp.toString());
        }
        for (mesescondias m : mesescondias.values()) {
            mescondias.add(m.toString());
        }
        log.info("la lista es: " + listagenero);
        log.info("El mes de " + mesescondias.AGOSTO + " tiene " + mesescondias.AGOSTO.getMes() + " días");
        modelo.addAttribute("periodicidad", p);
        modelo.addAttribute("mesesdelaño", mescondias);
        modelo.addAttribute("generos", listagenero);
        return "periodicidad/formularioperiodicidad";
    }

    @PostMapping("/guardarperiodoequipo")
    public String addperiodicidad(@Valid periodicidad p,
            Errors errores,
            Model modelo
    ) {
        if (errores.hasErrors()) {
            log.info("entro en el error");
            return "periodicidad/formularioperiodicidad";
        }
        LocalDate hoy = LocalDate.now();
        System.out.println("la infomracion es: " + p);
        String periodo = p.getPeriodofrecuencia();
        System.out.println("Periodo " + periodo);
        String seleccionmes = p.getDescripcionperiodicidad();
        System.out.println("Mes " + seleccionmes);
        int per = HallarPeriodicidadRecibiendoString(periodo);
        System.out.println("periodo numerico es: "+per);
        int nummes = HallarMesRecibienString(seleccionmes);
        System.out.println("mes numerico es: "+nummes);
        List<LocalDate> listafechas = new ArrayList<>();
        listafechas=VectorFechasLocalDate(per, nummes);
        System.out.println("listafechas: "+listafechas);
        System.out.println("hoy es: "+hoy);
        for(int i=0;i<listafechas.size();i++){
            if(hoy.isBefore(listafechas.get(i))){
                System.out.println("No hay mantenimiento... El siguiente es: "+listafechas.get(i).getYear()+" "+listafechas.get(i).getMonth());
            }else{
                System.out.println("Ups... !Ha vencido!! vencio el "+listafechas.get(i).getYear()+" "+listafechas.get(i).getMonth());
            }   
        }
        periodioservice.guardarperiodicidad(p);
        return "redirect:/listaperiodicidad";
    }

    @GetMapping("/pruebaperiodicidad/{codigo}")
    public String prueba(periodicidad p, Model modelo) {
        p = periodioservice.buscarperiodicidad(p);
        System.out.println("********** " + p);
//        seleccionfechaperidicidad(p);
        String anunciar = seleccionfechaperiodicidad(p);

        int campo = seleccionfechaperiodicidadnumero(p);

        modelo.addAttribute("campos", campo);

        return "periodicidad/ventanaprueba";
    }

    public String seleccionfechaperiodicidad(periodicidad p) {
        String mensaje = null;
        if (null == p.getDescripcionperiodicidad()) {
            return mensaje = "no hay fechas periodicas seleccionadas";
        } else {
            switch (p.getDescripcionperiodicidad()) {
                case "Semestral" -> {
                    return mensaje = "Debe digitar 2 fechas ";
                }
                case "Cuatrimestral" -> {
                    return mensaje = "Debe digitar 3 fechas";
                }
                case "Trimestral" -> {
                    return mensaje = "Debe digitar 4 fechas";
                }
                case "Bimestral" -> {
                    return mensaje = "Debe digitar 6 fechas";
                }
                default -> {
                    return mensaje = "No hay fechas";
                }
            }
        }
    }

    
    public List<LocalDate> VectorFechasLocalDate(int periodo, int mes) {
        LocalDate gf = LocalDate.now();
        Month nombremes = Month.of(mes);
//        System.out.println("mes recibido "+nombremes);
        LocalDate fg = LocalDate.of(gf.getYear(), nombremes, 1);
        int r = 12 / periodo;
//        System.out.println("periodos a guardar: " + r);
        LocalDate[] vectorfechas = new LocalDate[12 / periodo];
        List<LocalDate> programacionfechas = new ArrayList<>();
        for (int i = 0; i < r; i++) {
            if (i == 0) {
                vectorfechas[i] = fg;
                programacionfechas.add(fg);
            } else {
                fg = vectorfechas[i - 1];
                vectorfechas[i] = fg.plusMonths(periodo);
                programacionfechas.add(vectorfechas[i]);
            }
        }
        return programacionfechas;
    }
    
    
    public void programarperiodicidad(int periodo, int mes) {
        LocalDate gf = LocalDate.now();
        Month nombremes = Month.of(mes);
        System.out.println("mes recibido " + nombremes);
        LocalDate fg = LocalDate.of(gf.getYear(), nombremes, 1);
        int r = 12 / periodo;
        System.out.println("periodos a guardar: " + r);
        LocalDate[] vectorfechas = new LocalDate[12 / periodo];
        List<LocalDate> programacionfechas = new ArrayList<>();
        for (int i = 0; i < r; i++) {
            if (i == 0) {
                vectorfechas[i] = fg;
                programacionfechas.add(fg);
            } else {
                fg = vectorfechas[i - 1];
                vectorfechas[i] = fg.plusMonths(periodo);
                programacionfechas.add(vectorfechas[i]);
            }
        }
        Month testmes = Month.APRIL;
        LocalDate textfecha = programacionfechas.get(0);
        Month mostrar = textfecha.getMonth();
        int y = textfecha.getYear();
        System.out.println("estado " + mostrar.equals(testmes));
        System.out.println("monstrar año " + y);
        System.out.println("monstrar " + mostrar);
        System.out.println("textfecha " + textfecha);
        System.out.println("fechas registrada " + programacionfechas);
    }

    public int seleccionfechaperiodicidadnumero(periodicidad p) {
        int dato = 0;
        if (null == p.getDescripcionperiodicidad()) {
            return dato = 0;
        } else {
            return switch (p.getDescripcionperiodicidad()) {
                case "Semestral" ->
                    dato = 2;
                case "Cuatrimestral" ->
                    dato = 3;
                case "Trimestral" ->
                    dato = 4;
                case "Bimestral" ->
                    dato = 6;
                default ->
                    dato = 0;
            };
        }
    }

    public int HallarPeriodicidadRecibiendoString(String perfre) {
        int valor=0;
        String frecuencia = perfre;
        if (null == frecuencia) {
            return valor;
        } else return switch (frecuencia) {
            case "ANUAL" -> valor= periodofrecuencia.ANUAL.getCantidad();
            case "SEMESTRAL" -> valor= periodofrecuencia.SEMESTRAL.getCantidad();
            case "CUATRIMESTRAL" -> valor= periodofrecuencia.CUATRIMESTRAL.getCantidad();
            case "TRIMESTRAL" -> valor= periodofrecuencia.TRIMESTRAL.getCantidad();
            case "BIMESTRAL" -> valor= periodofrecuencia.BIMESTRAL.getCantidad();
            case "MENSUAL" -> valor= periodofrecuencia.MENSUAL.getCantidad();
            default -> valor;
        };
        
    }

    public int HallarMesRecibienString(String mes) {
        String selemes = mes;
        int numeromes= 0;
        if (null == selemes) {
            return numeromes;
        } else return switch (selemes) {
            case "ENERO" -> numeromes = mesescondias.ENERO.getMes();
            case "FEBRERO" -> numeromes = mesescondias.FEBRERO.getMes();
            case "MARZO" -> numeromes = mesescondias.MARZO.getMes();
            case "ABRIL" -> numeromes = mesescondias.ABRIL.getMes();
            case "MAYO" -> numeromes = mesescondias.MAYO.getMes();
            case "JUNIO" -> numeromes = mesescondias.JUNIO.getMes();
            case "JULIO" -> numeromes = mesescondias.JULIO.getMes();
            case "AGOSTO" -> numeromes = mesescondias.AGOSTO.getMes();
            case "SEPTIEMBRE" -> numeromes = mesescondias.SEPTIEMBRE.getMes();
            case "OCTUBRE" -> numeromes = mesescondias.OCTUBRE.getMes();
            case "NOVIEMBRE" -> numeromes = mesescondias.NOVIEMBRE.getMes();
            case "DICIEMBRE" -> numeromes = mesescondias.DICIEMBRE.getMes();
            default -> numeromes;
        };
    }
}
