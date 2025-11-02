package gmao.clinica.web;

import gmao.clinica.domain.cronograma;
import gmao.clinica.domain.equipo;
import gmao.clinica.domain.notificador;
import gmao.clinica.notificaciones.notificacionesinternas;
import gmao.clinica.service.cronogramaservice;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.notificadorservice;
import gmao.clinica.test.fechaslocaldate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@Slf4j
public class controladornotificador {

    private int dia;

    private final notificacionesinternas notiinternas;
    
    @Autowired()
    private notificadorservice notificatorservice;
    
    @Autowired()
    private cronogramaservice croservice;
    
    @Autowired
    private equiposervice eqservice;

    @Autowired
    public controladornotificador(notificacionesinternas ni) {
        this.notiinternas = ni;
    }

    @GetMapping("/pruebanotificacion")
    public String notificadorprueba(cronograma cr) {
        System.out.println("el dia antes es: " + dia);
        log.info("El día es: " + dia);
        fechaslocaldate fld = new fechaslocaldate();
        fld.fechatipolocaldate();
        var listacronograma = croservice.listarcronograma();
        if (listacronograma == null || listacronograma.isEmpty()) {
            System.out.println("la lista se encuentra vacia");
        } else {
            log.info("lista cronograma " + listacronograma);
            Integer codigo = listacronograma.get(0).getCodigo();
            System.out.println("codigo " + codigo);
            for (cronograma c : listacronograma) {
                System.out.println("c: " + c);
            }

            var listacronogeneral = croservice.findCronogramaByEquipServiAsigPeriodicidad();
            for (Object[] o : listacronogeneral) {
                System.out.println("objeto: " + o);
            }

            cr.setCodigo(codigo);
            cr = croservice.buscarcronograma(cr);
            int diarecordar = cr.getRecordarme();

            System.out.println("diarecordar: " + diarecordar);
            String fecha = cr.getFecharegistro();
            difenciasfechas(fecha);
            System.out.println("el dia es: " + dia);
            if (dia <= diarecordar) {
                System.out.println("Ha vencido");
            } else {
                System.out.println("Esta a tiempo");
            }
        }
        return "redirect:/";
    }

    @ResponseBody
    @GetMapping("/notificador")
    public String eventonotificador(@RequestParam("nombre") String name) {
        Object mensaje = notiinternas.testfechas();
        return "hola miguel\n " + mensaje;
    }

    @GetMapping("/notificador1")
    public String presentacioninforme(Model modelo) {
        Object lista = notiinternas.testfechas();
        Object listnotifi = notiinternas.getListanotificaciones(); 
        System.out.println("listnotifi " + listnotifi);
        String nombres = "Miguel Arcadio";
        String apellidos = "Arango Luna";
        
        String correo = "miguel.arango@tpdindustrial.co";
        System.out.println("lista: **** "+lista);
        modelo.addAttribute("lista", lista);
        modelo.addAttribute("name", nombres);
        modelo.addAttribute("lastname", apellidos);
        modelo.addAttribute("mail", correo);
        return "notificacion/listanotificaciones";
    }
    
    @GetMapping("/notificador2")
    public String presentacioninforme1(Model modelo) {
        var lista = notificatorservice.listarnotificador();
        var lista1= croservice.findbuscarestadonotificacion(false);
        log.info("lista1 "+lista1);
//        log.info("lista2 "+lista2);
        List<Object> lista2= new ArrayList<>();
        for(Object[] o:lista1){
            Map<String,Object> m =new HashMap<>();
            m.put("estado", Boolean.toString(Boolean.parseBoolean(o[0].toString())));//estado
            m.put("nombreequipo", (String) o[4]);//namequipo
            m.put("codigoequipo", Integer.valueOf(o[6].toString()));//codigoequipo
            m.put("tiposervicio", (String) o[1]);//servicio
            m.put("mesbase", (String) o[2]);//mes periodo base
            m.put("tipofrecuencia", (String) o[3]);//frecuencia
            m.put("fecha", (String) o[5]);//fecha
            m.put("codigonotificador", Integer.valueOf(o[7].toString()));
            m.put("mensaje","activado");
            System.out.println("m "+m);
            lista2.add(m);
        }
        log.info("m "+lista2);
        
        modelo.addAttribute("lista", lista2);
        return "notificacion/listanotificaciones2";
    }

// Método para convertir el string en una lista
    private List<Map<String, String>> parsearLista(String data) {
        // Limpiar el string para extraer los datos dentro de los corchetes
        data = data.substring(data.indexOf("[") + 1, data.lastIndexOf("]")).trim();
        // Dividir en objetos individuales
        String[] items = data.split("}, \\{");
        List<Map<String, String>> lista = new ArrayList<>();

        for (String item : items) {
            // Eliminar llaves sobrantes
            item = item.replace("{", "").replace("}", "").trim();

            // Dividir cada par clave-valor
            String[] pairs = item.split(", ");
            Map<String, String> map = new HashMap<>();
            for (String pair : pairs) {
                String[] keyValue = pair.split("=", 2);
                map.put(keyValue[0].trim(), keyValue[1].trim());
            }

            // Agregar el mapa a la lista
            lista.add(map);
        }
        return lista;
    }

    public void difenciasfechas(String fecha) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        System.out.println("********   la fecha es: " + fecha);
        Date hoy = new Date();
        String fechah = sdf.format(hoy);
        System.out.println("fechah: " + fechah);
        try {
            Date fecha1;
            Date fecha2;
            fecha1 = sdf.parse(fecha);
            fecha2 = sdf.parse(fechah);
            System.out.println("fecha1: " + fecha1);
            System.out.println("fecha2: " + fecha2);
            long difmes = fecha1.getTime() - fecha2.getTime();
            TimeUnit tiempo = TimeUnit.DAYS;
            difmes = tiempo.convert(difmes, TimeUnit.MILLISECONDS);
            System.out.println("la diferencia es: " + difmes);
            dia = (int) difmes;
        } catch (ParseException pe) {
            System.out.println("Error: \n" + pe);
        }
    }

    public void desfragmentarfecha(String fechaentrante) {
        String fecha = fechaentrante;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
        Date hoy = new Date();
        String fecha1 = sdf.format(hoy);
        System.out.println("la fecha de hoy es: " + hoy);
        System.out.println("la fecha modificada es: " + fecha1);
    }

    public void guardarfrecuencia(int periodo, int mes) {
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

    @GetMapping("/editarnotificacion/{codigo}")
    public String editnotificacion(equipo e) {
        System.out.println("el equipo a editar es: " + e);
        return "redirect:/";
    }

    @GetMapping("/eliminarnotificacion")
    public String deletenotificacion(@RequestParam("periodo") String periodo) {
        System.out.println("el equipo a eliminar es: " + periodo);
        notiinternas.limpiar();
//        return "redirect:/notificador1";
        return "notificacion/listanotificaciones";
    }
    
    @GetMapping("/generareportenotificador/{codigo}")
    public String generareporte(equipo e,Model modelo){
        System.out.println("desde el controladornotificador \n"+e);
        e = eqservice.buscararequipo(e);
        System.out.println("equipo: \n"+e);
        return "redirect:/";
    }
}
