package gmao.clinica.web;

import gmao.clinica.domain.cronograma;
import gmao.clinica.domain.equipo;
import gmao.clinica.domain.notificador;
import gmao.clinica.domain.servicio_periodo;
import gmao.clinica.service.actividadservice;
import gmao.clinica.service.asignacionservice;
import gmao.clinica.service.cronogramaservice;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.notificadorservice;
import gmao.clinica.service.operarioservice;
import gmao.clinica.test.CalcularCalendarioFechasConLocalDate;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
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
public class controladorcronograma {

    @Autowired
    private CalcularCalendarioFechasConLocalDate calculafechas;

    @Autowired
    private equiposervice equiposervice;

    @Autowired
    private asignacionservice aservice;

    @Autowired
    private actividadservice actividadservice;

    @Autowired
    private cronogramaservice cronoservice;

    @Autowired
    private notificadorservice notiservice;
    
    @Autowired
    private operarioservice operarioservicio;

    @GetMapping("/cronograma/{codigo}")
    public String ventanacronograma(equipo e, Model modelo) {
        e = equiposervice.buscararequipo(e);
//        servicio_periodo sp = new servicio_periodo();
        log.info("**** Estas en la clase controladorcronograma en el metodo cronograma/{codigo} *****");
        System.out.println("el equipo buscado es: " + e);
        var listasignacion = aservice.listaasignacion();
        log.info("listasignacion " + listasignacion);
        modelo.addAttribute("equipo", e);
        modelo.addAttribute("listaasignacion", listasignacion);
        return "prueba/asignarservicio";
    }

    @GetMapping("/ventanacronograma")
    public String cronograma(equipo e, Model modelo) {
        System.out.println("Ir a ventana cronograma");
        log.info("Bienvenido a la ventana cronograma");
        var listacronograma = cronoservice.listarcronograma();
        var listacro = cronoservice.findCronogramaByEquipServiAsigPeriodicidad();
        List<Map<String, Object>> m = new ArrayList<>();
        for (Object[] o : listacro) {
            Map<String, Object> ma = new HashMap<>();
            ma.put("codigo", Integer.valueOf(o[0].toString()));
            ma.put("Descripcion", (String) o[1]);
            ma.put("Frecuencia", (String) o[2]);
            ma.put("Tiposervicio", (String) o[3]);
            ma.put("Recordarme", Integer.valueOf(o[4].toString()));
            ma.put("Descripcionperiodicidad", (String) o[5]);
            System.out.println("matris: " + ma);
            m.add(ma);
        }
//        modelo.addAttribute("cronograma", m);
        modelo.addAttribute("cronograma", listacronograma);
        return "cronogramamanto/listacronograma";
    }

    @GetMapping("/listarcronograma")
    public String listarcrono(cronograma cr, Model modelo) {
        List<Map<String, Object>> m = new ArrayList<>();
        var listacro = cronoservice.findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion();
        for (Object[] o : listacro) {
            Map<String, Object> ma = new HashMap<>();
            ma.put("Servicio", (String) o[0]);
            ma.put("Descripcion", (String) o[1]);
            ma.put("Frecuencia", (String) o[2]);
            String periodoletra = (String) o[2];
            ma.put("Nameequipo", (String) o[3]);
            ma.put("recordarme", Integer.parseInt(o[4].toString()));
            int periodo = calculafechas.HallarPeriodicidadRecibiendoString(periodoletra);
            String mesletra = (String) o[1];
            int mes = calculafechas.HallarMesRecibienString(mesletra);
            // Generar lista de fechas
            List<LocalDate> fechas = calculafechas.VectorFechasLocalDate(periodo, mes);
            // Configurar formato de fechas en español
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM", new Locale("es", "MX"));
            // Añadir fechas formateadas al mapa 
            ma.put("Mes", fechas.stream()
                    .map(fecha -> fecha.format(formatter)) // Formatear en español
                    .collect(Collectors.joining(" - ")));  // Unir con ", "
            m.add(ma);
            fechas.forEach(System.out::print);
        }

        modelo.addAttribute("cronograma", m);
        return "cronogramamanto/listacronograma";
    }

    @GetMapping("/agregarcronograma")
    public String addcronograma(cronograma cr, Model modelo) {
        var listaequipo = equiposervice.listarequipo();
        var listequipo = equiposervice.findConsultaespecial1();
        var listaoperario = operarioservicio.listaoperarios();
        List<Map<String, String>> matris = new ArrayList<>();
        for (Object[] o : listequipo) {
            Map<String, String> eq = new HashMap<>();
            eq.put("codigo", String.valueOf(o[0]));
            eq.put("descripcion", (String) o[1]);
            matris.add(eq);
        }
        modelo.addAttribute("equipo", listequipo);
        modelo.addAttribute("equipo1", matris);
        modelo.addAttribute("cronograma", cr);
        modelo.addAttribute("operario",listaoperario);
        return "cronogramamanto/formulariocronograma";
    }

    @PostMapping("/guardarcronograma")
    public String savecronograma(@Valid cronograma cr,
            Errors errores, @RequestParam("selectequipo") String equipo,
            equipo e) {
        if (errores.hasErrors()) {
            return "cronogramamanto/formulariocronograma";
        }
//        notificador notificacion = new notificador();
        cronoservice.guardarcronograma(cr);
        System.out.println("cr: " + cronoservice.listarcronograma());
        log.info("cr " + cr);
        Integer codigoequipo = Integer.valueOf(equipo);
        e.setCodigo(codigoequipo);
        e = equiposervice.buscararequipo(e);
        e.setEstadocronograma(true);
        log.info("Estadocronograma del equipo " + e.isEstadocronograma());
        System.out.println("e " + e);
        cr.setEquip(e);
        cronoservice.guardarcronograma(cr);
        guardarequiponotificador(codigoequipo);
        log.info("mensaje completo: " + e + " +++ " + equipo);
        return "redirect:/listarcronograma";
    }

    
    /**
     * Este metodo es para practicar cuando se consulta en la base e datos
     * para notificar por correo el estado de los equipos que estan por  
     * vencer el mantenimiento preventivo.
     * @return 
     */
    @GetMapping("/testnotificador")
    public String testnotificadoragenda() {
        log.info("hola miguel");
        LocalDate hoy = LocalDate.now();
        var listanotificaciones = notiservice.listarnotificador();
        var listaestadonotificaciones = cronoservice.findbuscarestadonotificacion(false);
        log.info("lista de estado "+listaestadonotificaciones);
        for (Object[] o:listaestadonotificaciones){
            Map<String,String> ln = new HashMap<>();
            boolean estatus = Boolean.parseBoolean(o[0].toString());
            ln.put("Servicio",Boolean.toString(Boolean.parseBoolean(o[0].toString())));
            ln.put("Fecha",(String)o[1]);
            ln.put("Periodicidad", (String) o[2]);
            LocalDate dateagenda = LocalDate.parse(o[5].toString());
            System.out.println("dateagenda "+dateagenda);
            if((dateagenda.isAfter(hoy)|| dateagenda.equals(hoy)) && estatus==false ){
                ln.put("Mensaje", "Debe hacer mantenimiento preventivo");
            }else{
                ln.put("Mensaje", "No hay mantenimiento preventivo");
            }
            ln.put("Agenda", (String) o[5]);
            System.out.println("Informacion "+ln);
        }
        return "redirect:/";
    }

    @GetMapping("/editarcronograma/{codigo}")
    public String editcronograma(cronograma cr, Model modelo) {
        cr = cronoservice.buscarcronograma(cr);
        String ob = "MULTIMETRO";
        System.out.println("entro aquí*****");
//        var lista = cronoservice.findCronogramaByServicio(ob);
//        System.out.println("La lista es"+lista);
        List<Object[]> lista = cronoservice.findCronogramaByServicio(ob);
        System.out.println("lista====> "+lista);
        List<Map<String, String>> matris = new ArrayList<>();
        for (Object[] o : lista) {
            Map<String, String> cro = new HashMap<>();
            
            cro.put("Tiposervicio", (String) o[0]);
            cro.put("Descripcion", (String) o[1]);
            cro.put("Frecuencia", (String) o[2]);
            cro.put("Ubicacion", (String) o[3]);
            matris.add(cro);
        }
        return "cronogramamanto/formulariocronograma";
    }

    @GetMapping("/eliminarcronograma")
    public String deletecronograma(cronograma cr) {
        cronoservice.eliminarcronograma(cr);
        return "redirect:/listarcronograma";
    }

    /**
     * Este metodo guarda, guarda el equipo segun el codigo de este debe
     * consultar el
     */
    public void guardaragendarecordatoriosequiposmantenimientospreventivos() {
        Integer codigoequipo = 9;
        guardarequiponotificador(codigoequipo);
    }

    /**
     * Recibe el codigo del equipo y busca en la base de datos de la tabla cronograma
     * el codigo del equipo, para luego realizar la correspondiente fecha y guardarlo en la tabla
     * notificacion de la base de datos
     */
    public String guardarequiponotificador(int codigoequipo) {
        LocalDate fechaprueba = LocalDate.now();
        List<Map<String, Object>> m = new ArrayList<>();
        List<LocalDate> listafecha = new ArrayList<>();
        var listaequipomesperiodo = cronoservice.findbuscarmesbaseyperiodicidad(codigoequipo);
        for (Object[] o : listaequipomesperiodo) {
            Map<String, Object> ma = new HashMap<>();
            ma.put("Mesperiodicidadbase", (String) o[0]);
            ma.put("Periododefrecuencia", (String) o[1]);
            ma.put("Descripcionequipo", (String) o[2]);
            String periodoletra = (String) o[1];
            System.out.println("periodoletra " + o[2]);
            ma.put("Redordarme", Integer.valueOf(o[3].toString()));
            System.out.println("mesperiodobase " + o[0] + " frecuencia " + o[1] + " descripoequpo " + o[2] + " remember " + o[3]);
            int periodo = calculafechas.HallarPeriodicidadRecibiendoString(periodoletra);
            String mesletra = (String) o[0];
            System.out.println("mesletra: " + periodo);
            int recordar = Integer.valueOf(o[3].toString());
            System.out.println("dia a recordar " + recordar);
            int mes = calculafechas.HallarMesRecibienString(mesletra);
            System.out.println("mesletra: " + mes);
            List<LocalDate> fechas = calculafechas.VectorFechasLocalDate(periodo, mes);
            System.out.println("fechas lista " + fechas);
            for (LocalDate f : fechas) {
                fecharecordar(recordar, f);
                listafecha.add(fecharecordar(recordar, f));
            }
            System.out.println("****** listafecha *******: " + listafecha);

            equipo e = new equipo();
            e.setCodigo(codigoequipo);
            e = equiposervice.buscararequipo(e);

            List<notificador> listanotificador = new ArrayList<>();
            for (LocalDate f : listafecha) {
                System.out.println("Tamaño listafecha: " + listafecha.size());
                notificador notifica = new notificador();
                notifica.setEquip(e);
                notifica.setEstado(false);
                notifica.setMensaje("mensaje");
                notifica.setFecha(f.toString());
                listanotificador.add(notifica);
                log.info("\n Fecha: " + f + "\n Listanotificador: " + listanotificador + "\n Listafecha: " + listafecha);
                notiservice.guardarlistanotificador(listanotificador);
            }
            System.out.println("el equipo es: " + e);
            m.add(ma);
        }
        return "el resultado es " + m;
    }

    /**
    Este metodo recibe dos parametros el remember (corresponde al dia a recordar) y la fechalista
    (corresponde al mes de la lista).
    Este metodo retorna un tipo de dato localdate.
     */
    public LocalDate fecharecordar(int remember, LocalDate fechalista) {
        Month m = Month.of(fechalista.getMonthValue());
        m = m.minus(1);
        YearMonth diadelmes = YearMonth.of(fechalista.getYear(), m);
        LocalDate fecha = LocalDate.of(fechalista.getYear(), m, diadelmes.lengthOfMonth() - remember);
        return fecha;
    }
    

    
}
