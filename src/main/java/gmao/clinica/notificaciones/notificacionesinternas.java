package gmao.clinica.notificaciones;

import gmao.clinica.domain.cronograma;
import gmao.clinica.mail.correo;
import gmao.clinica.service.cronogramaservice;
import gmao.clinica.test.CalcularCalendarioFechasConLocalDate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class notificacionesinternas {

    private int dia;

    private List<Object> listanotificaciones = new ArrayList<>();

    public List<Object> getListanotificaciones() {
        return listanotificaciones;
    }

    public void setListanotificaciones(List<Object> listanotificaciones) {
        this.listanotificaciones = listanotificaciones;
    }

    @Autowired
    private CalcularCalendarioFechasConLocalDate calculafechas;

    @Autowired
    private cronogramaservice croservice;

    @Autowired
    private correo emailservice;

    private cronograma cr;

    @Scheduled(cron = "0 14 14 * * *")
//    @Scheduled(cron = "0 */1 * * * *")
    public void notificarevento() {
        cr = new cronograma();
        System.out.println("se ha notificado el siguiente evento ");
        System.out.println("el dia antes es: " + dia);
        var listacronograma = croservice.listarcronograma();
        System.out.println("lista cronograma " + listacronograma);
        if (listacronograma == null || listacronograma.isEmpty()) {
            System.out.println("La lista se encuentra nula o vacia");
        } else {
//            String destinatario="miguelarango3777@hotmail.com";
            String destinatario = "miguelarango3777@hotmail.com,arcadio37@gmail.com,miguel.arangoindutronica@gmail.com";
            String[] destinatarioarray = destinatario.split(",");
            String cuerpo = "Este es una prueba";
            String texto = "Este es un mensaje desde el Schenduled para enviar correos";
            Integer codigo = listacronograma.get(1).getCodigo();

            cr.setCodigo(codigo);
            cr = croservice.buscarcronograma(cr);
            int diarecordar = cr.getRecordarme();
            System.out.println("diarecordar: " + diarecordar);
            String fecha = cr.getFecharegistro();
            difenciasfechas(fecha);
            System.out.println("el dia es: " + dia);
            if (dia <= diarecordar) {
                System.out.println("Ha vencido");
//                emailservice.enviarcorreo(destinatario,cuerpo, texto);
                emailservice.enviarcorreo(destinatarioarray, cuerpo, texto);
                System.out.println("salio exitosamente");
            } else {
                System.out.println("Esta a tiempo");
            }
        }
    }

    public void diferenciadate(int ano, int mes, int ddia) {
        LocalDate fechahoy = LocalDate.now();
        LocalDate fecha = LocalDate.of(ano, mes, ddia);
        long diasDiferencia = ChronoUnit.DAYS.between(fechahoy, fecha);
        dia = (int) diasDiferencia;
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

//    @Scheduled(cron = "0 */1 * * * *")
    public void recordatoriocronograma() {
        var listacro = croservice.findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion();
        List<Object[]> listacrono = croservice.findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion();
        listacrono.forEach(cro -> {
            System.out.print("Tipo de servicio" + cro.getClass().getName());
        });
        System.out.println("el tamaño de la lista es: " + listacro.size());
        System.out.println("\n ***");
        List<Integer> listaejemplo = listacro.stream().
                map(ls -> ls.length).
                collect(Collectors.toList());
        System.out.println("\n ***");
        System.out.println("desde la clase notificacionesinternas \n***");
        LocalDateTime fechahoy = LocalDateTime.now();
        System.out.println("la fecha es: " + fechahoy);
        List<Map<String, Object>> listamap = new ArrayList<>();
        for (Object[] prueba : listacrono) {
            Map<String, Object> ma = new HashMap<>();
            ma.put("servicio", (String) prueba[0]);
            ma.put("descripcion", (String) prueba[1]);
            ma.put("frecuencia", (String) prueba[2]);
            ma.put("nameequipo", (String) prueba[3]);
            ma.put("dias a recordar", Integer.parseInt(prueba[4].toString()));
//            System.out.println("prueba "+prueba);
            listamap.add(ma);
        }
        System.out.println("la lista es: " + listamap);
        for (Object o : listamap) {
            System.out.println("o " + o);
        }
        for (Map<String, Object> map : listamap) {
            String d = (String) map.get("servicio");
            Integer diasARecordar = (Integer) map.get("dias a recordar");

            System.out.println("servicio " + d);
            System.out.println("Días a recordar: " + diasARecordar);
        }

        listamap.stream()
                .map(map -> (Integer) map.get("dias a recordar")) // Extraer solo "dias a recordar"
                .forEach(diasARecordar -> System.out.println("Días a recordar: " + diasARecordar));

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
            listamap.add(ma);

// Añadir fechas al mapa sin formato
            ma.put("Mes", fechas.stream()
                    .map(LocalDate::toString) // Convertir a cadena en formato ISO (yyyy-MM-dd)
                    .collect(Collectors.joining(" - ")));  // Unir con " - "
            listamap.add(ma);

            ma.put("mess", fechas.stream()
                    .map(fecha -> fecha.getMonth().toString())
                    .collect(Collectors.toList()));
            System.out.println("ma " + ma);
        }

        for (Map<String, Object> o : listamap) {
            System.out.println("fechas: " + o.get("Mes"));
        }

    }

//    @Scheduled(cron = "0 10 * * * *")
    public List<Object> testfechas() {
        var listacro = croservice.findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion();
        System.out.println("el tamaño de la fecha es: " + listacro.size());
        LocalDate dateactual = LocalDate.now();
        int mes = dateactual.getMonthValue();
        int periodo = listacro.get(0).length;
        List<Object> informacion = new ArrayList<>();
        for (Object[] o : listacro) {
            Map<String, Object> ol = new HashMap<>();
            ol.put("Tiposervicio", (String) o[0]);
            ol.put("Mes", (String) o[1]);
            ol.put("Periodicidad", (String) o[2]);
            ol.put("Equipo", (String) o[3]);
            ol.put("Recordarme", (Integer) o[4]);
            ol.put("CodigoEquipo", (Integer) o[5]);
            int recordatorio = (Integer) o[4];
            String textoperiodo = (String) o[2];
            String textomes = (String) o[1];
            int numeroperiodo = calculafechas.HallarPeriodicidadRecibiendoString(textoperiodo);
            int numeromes = calculafechas.HallarMesRecibienString(textomes);
            List<LocalDate> calendariodefechas = calculafechas.VectorFechasLocalDate(numeroperiodo, numeromes);
            int x = validarfecha(calendariodefechas);

//            for(LocalDate fechagenda:calendariodefechas){
//                
//            }
            String estado = "No hay nada programado " + calendariodefechas.get(0).toString();
            String mensaje = vigencia(calendariodefechas.get(x).getMonthValue(), recordatorio);
            System.out.println("mensaje: " + mensaje);
            ol.put("Estado", mensaje);
            ol.put("mensaje", mensaje);
            System.out.println("informacion " + informacion);
            informacion.add(ol);
        }

//        listanotificaciones = informacion;
        System.out.println("Elementos registrados:**** \n" + informacion);
        return informacion;
    }

    public void limpiar() {
        listanotificaciones.clear();
    }

    /*
 Este metodo recibe la cadena de list tipo LocalDate y verifica en que posición corresponde el mes
 por ejemplo si cuenta con la siguiente informacion [2025-02-01, 2025-08-01]; compara la fecha actual
 con la lista y dice si el mes es el correspondiente.
     */
    public int validarfecha(List<LocalDate> fe) {
        LocalDate dateactual = LocalDate.now();
        System.out.println("dateactual " + dateactual);
        System.out.println("fe " + fe);
        int tamano = fe.size();
        for (int i = 0; i < fe.size(); i++) {
            if (dateactual.getMonthValue() <= fe.get(i).getMonthValue()) {
                tamano = i;
                break;
            } else {
            }
        }
        return tamano;
    }

    /*
 Este metodo valida el correspondiente al mes que esta calendariofechas del arraylist   
     */
    public String vigencia(int numeromes, int diaremember) {
        System.out.println("El número del mes es: " + numeromes + " y el recordatorio es: " + diaremember);
        LocalDate fh = LocalDate.now();
        LocalDate fc = LocalDate.now();
        int year = fh.getYear();
        int mes = fh.getMonthValue();
        int diasdelmesfh = fh.getDayOfMonth();
        System.out.println("year " + year + " mes " + mes + " diapresente " + diasdelmesfh);
        int diferencia = numeromes - mes;//resta el mes programado menos el mes actual
        System.out.println("difencia: " + diferencia);
        YearMonth disdelmes = YearMonth.of(year, mes);
        int diasdelmes = disdelmes.lengthOfMonth();
        System.out.println("El año presente es: " + year + ", el mes: " + mes + " y tiene: " + diasdelmes + " días");
        int d = YearMonth.of(year, mes).lengthOfMonth();
        System.out.println("d: " + d);
        if (diferencia == 1) {
            System.out.println("El mes presente, tiene: " + diasdelmes + " - diaremember " + diaremember);
            diferencia = diasdelmes - diaremember;
            System.out.println("Diferencia " + diferencia);
            fh = LocalDate.of(year, mes, diferencia);
            System.out.println("Fecha actualizada: " + fh);
            boolean es = ((fh.isBefore(fc))) ? true : false;
            System.out.println("Estado " + es);

            return (es) ? "Hacer mantenimiento" : "No hacer mantenimiento";
        }
        return "No hay nada";
    }

    public String vigencia1(int numeromes, int diaremember) {
        String respuesta = null;
        System.out.println("El número del mes es: " + numeromes + " y el recordatorio es: " + diaremember);
        LocalDate fh = LocalDate.now();
        LocalDate fc = LocalDate.now();
        int year = fh.getYear();
        int mes = fh.getMonthValue();
        int diapresente = fh.getDayOfMonth();
        System.out.println("year " + year + " mes " + mes + " diapresente " + diapresente);
        int diferencia = numeromes - mes;//resta el mes programado menos el mes actual
        YearMonth disdelmes = YearMonth.of(year, mes);
        int diasdelmes = disdelmes.lengthOfMonth();
        System.out.println("el mes es: " + mes);
        System.out.println("dia del mes: " + diasdelmes);
        System.out.println("diaremember: " + diaremember);
        int d = YearMonth.of(year, mes).lengthOfMonth();
        if (diferencia == 1) {
            System.out.println("diapresente: " + diapresente + " - diaremember " + diaremember);
            diferencia = diapresente - diaremember;
            fh = LocalDate.of(year, mes, diferencia);
            System.out.println("Fecha actualizada: " + fh);
            System.out.println("Diferencia " + diferencia);
            if (diferencia <= 0) {
                respuesta = "Hacer mantenimiento";
            } else {
                respuesta = "No tiene mantenimiento preventivo";
            } //return (diferencia <= 0) ? " Hacer mantenimiento " : " No tiene mantenimiento preventivo ";
        }
        return respuesta;
    }
    
//    @Scheduled(cron = "0 10 * * * *")
    public List<Object> consultafechasclasenotificador() {
        var lista = croservice.findbuscarestadonotificacion(false);
        var listacro = croservice.findByCronogramaEquipoServicioAsignacionPeriodicidadUbicacion();
        LocalDate dateactual = LocalDate.now();
        int mes = dateactual.getMonthValue();
        int periodo = listacro.get(0).length;
        List<Object> informacion = new ArrayList<>();
        for (Object[] o : listacro) {
            Map<String, Object> ol = new HashMap<>();
            ol.put("Tiposervicio", (String) o[0]);
            ol.put("Mes", (String) o[1]);
            ol.put("Periodicidad", (String) o[2]);
            ol.put("Equipo", (String) o[3]);
            ol.put("Recordarme", (Integer) o[4]);
            ol.put("CodigoEquipo", (Integer) o[5]);
            int recordatorio = (Integer) o[4];
            String textoperiodo = (String) o[2];
            String textomes = (String) o[1];
            int numeroperiodo = calculafechas.HallarPeriodicidadRecibiendoString(textoperiodo);
            int numeromes = calculafechas.HallarMesRecibienString(textomes);
            List<LocalDate> calendariodefechas = calculafechas.VectorFechasLocalDate(numeroperiodo, numeromes);
            int x = validarfecha(calendariodefechas);
            String estado = "No hay nada programado " + calendariodefechas.get(0).toString();
            String mensaje = vigencia(calendariodefechas.get(x).getMonthValue(), recordatorio);
            System.out.println("mensaje: " + mensaje);
            ol.put("Estado", mensaje);
            ol.put("mensaje", mensaje);
            System.out.println("informacion " + informacion);
            informacion.add(ol);
        }
        return informacion;
    }

}
