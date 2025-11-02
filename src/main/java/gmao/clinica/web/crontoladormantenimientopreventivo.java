package gmao.clinica.web;

import gmao.clinica.domain.actividad;
import gmao.clinica.domain.cronograma;
import gmao.clinica.domain.equipo;
import gmao.clinica.domain.garantia;
import gmao.clinica.domain.mantenimientopreventivo;
import gmao.clinica.domain.notificador;
import gmao.clinica.domain.operario;
import gmao.clinica.domain.reporte;
import gmao.clinica.service.actividadservice;
import gmao.clinica.service.cronogramaservice;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.mantenimientopreventivoservice;
import gmao.clinica.service.notificadorservice;
import gmao.clinica.service.operarioservice;
import gmao.clinica.service.reporteservice;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.Year;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@Slf4j
public class crontoladormantenimientopreventivo {

    @Autowired
    private mantenimientopreventivoservice mantoservice;

    @Autowired
    private cronogramaservice cronoservice;

    @Autowired
    private operarioservice opeservice;

    @Autowired
    private actividadservice actservice;

    @Autowired
    private equiposervice equiservice;

    @Autowired
    private reporteservice reporservice;

    @Autowired
    private notificadorservice notiservice;

    @Value("${ruta.carpeta.imagenes}")
    private String rutacarpeta;

    /**
     *
     * @param mp
     * @param modelo
     * @return Envia los parametros para la tabla de
     * mantenimiento/listamantenimientopreventivo
     */
    @GetMapping("/listamantenimientopreventivo")
    public String listamantenimiento(mantenimientopreventivo mp, Model modelo) {
        var listamanto = mantoservice.listarmantenimientopreventivo();
        var listarnotificacion = notiservice.estadonotificaciones();
        for (mantenimientopreventivo m : listamanto) {
            System.out.println("mantenimientopreventivo: " + m);
        }
//        var listasconsultaespecial = mantoservice.findconsultaespecial();
//        List<Map<String, Object>> lista = new ArrayList<>();
//        for (Object[] consultaespecial : listasconsultaespecial) {
//            Map<String, Object> mat = new HashMap<>();
//            mat.put("codigonotificador", (Integer) consultaespecial[0]);
//            mat.put("fechaprogramada", (String) consultaespecial[1]);
//            mat.put("estadonotificador", (Boolean) consultaespecial[4]);
//            mat.put("descripcion", (String) consultaespecial[7]);
//            mat.put("seriequipo", (String) consultaespecial[16]);
//            mat.put("codigoequipo", (Integer) consultaespecial[3]);
//            mat.put("nombrepersona", (String) consultaespecial[35]);
//            lista.add(mat);
//        }
//        log.info("Lita con la consulta especial: " + lista);
//        modelo.addAttribute("consultaespecial", lista);
        modelo.addAttribute("listamantemiento", listamanto);
        modelo.addAttribute("estadoreporte", listarnotificacion);
        log.info("Estas en el metodo de la listamatenimiento");
        System.out.println("estas en el metodo de /listamantemientopreventivo clase controladormantenimientopreventivo");
        return "mantenimiento/listamantenimientopreventivo";
    }

    @GetMapping("/ventanamanto")
    private String ventanamanto(mantenimientopreventivo mp, Model modelo) {
        return "redirect:/listamantenimientopreventivo";
    }

    /**
     *
     * @param mp
     * @param modelo
     * @return
     */
    @GetMapping("/agregarmantenimientopreventivo")
    public String registrarmantenimiento(mantenimientopreventivo mp, Model modelo) {
        Map<String, String> listanotificaciones = new HashMap<>();
        listanotificaciones.put("codigonotificador", "vacio");
        listanotificaciones.put("codigodate", "vacio");
        List<Map<String, String>> lm = new ArrayList<>();
        lm.add(listanotificaciones);
        modelo.addAttribute("pruebampap", listanotificaciones);
        modelo.addAttribute("codigosnotificaciones", lm);
        var listacrono = cronoservice.listarcronograma();//cronoservice.listarcronograma()
        var listaoperario = opeservice.listaoperarios();
        modelo.addAttribute("listacronograma", listacrono);
        modelo.addAttribute("listaoperario", listaoperario);
        return "mantenimiento/formulariomantenimientopreventivo";
    }

    /**
     *
     * @param mp
     * @param selecequipo
     * @param selectoperario
     * @param codigonotificador
     * @param fechanotificador
     * @return
     */
    @PostMapping("/guardarmantenimientopreventivo")
    public String savemantenimientopreventivo(mantenimientopreventivo mp,
            @RequestParam("selectequipo") String selecequipo,
            @RequestParam("selectoperario") String selectoperario,
            @RequestParam("codigonotificador") String codigonotificador,
            @RequestParam("codigodate") String fechanotificador,
            Model modelo) {
        log.info("selectequipo: " + selecequipo);
        log.info("codigonotificador: " + codigonotificador);
        log.info("codigodate: " + fechanotificador);
        log.info("mantenimiento " + mp);
        mp.setFecharegistro(fechanotificador);
        int codcronograma = Integer.parseInt(selecequipo);
        int codoperario = Integer.parseInt(selectoperario);
        cronograma c = new cronograma();
        operario o = new operario();
        if ("vacio".equals(codigonotificador) && "vacio".equals(fechanotificador)) {
//            mantoservice.listarmantenimientopreventivo();
            log.info("El codigo del operario es: " + codoperario);
            log.info("El codigo del cronograma es: " + codcronograma);

            c.setCodigo(codcronograma);
            c = cronoservice.buscarcronograma(c);
            o.setCodigo(codoperario);
            o = opeservice.buscaroperario(o);
            log.info("Cronograma: " + c);
            log.info("Operario: " + o);
            mp.setFecharegistro(fechanotificador);
            mp.setCrono(c);
            mp.setOper(o);
            mantoservice.guardarmantenimientopreventivo(mp);
            log.info("condicional vacio de ambos parametros ");
            return "redirect:/listamantenimientopreventivo";
        } else {
            c.setCodigo(codcronograma);
            c = cronoservice.buscarcronograma(c);
            o.setCodigo(codoperario);
            o = opeservice.buscaroperario(o);
            mp.setFecharegistro(fechanotificador);
            mp.setFallareportada("no reporta");
            mp.setDescripcionservicio("no registra");
            mp.setObservaciondespuesdelservicio("no hay novedades");
            mp.setCrono(c);
            mp.setOper(o);
            mantoservice.guardarmantenimientopreventivo(mp);
            log.info("los datos recibidos son:\n " + codigonotificador + " fecha " + fechanotificador);
            log.info("En el else ");
            var listamanto = mantoservice.listarmantenimientopreventivo();
            for (mantenimientopreventivo m : listamanto) {
                System.out.println("mantenimientopreventivo: " + m);
            }
            log.info("Mensajes: cod notificador " + codigonotificador + " fecha: " + fechanotificador);
            modelo.addAttribute("codnotifier", codigonotificador);
            modelo.addAttribute("fechacalendar", fechanotificador);
            modelo.addAttribute("listamantemiento", listamanto);
            return "mantenimiento/listamantenimientopreventivo";
        }
    }

    @PostMapping("/guardaractividadesreporte")
    public String saveactividadereporte(actividad a) {

        System.out.println("los resultado de actividad son:\n " + a);
        return "redirect:/";
    }

    /**
     *
     * @param lista
     * @param observacon
     * @return
     */
    @PostMapping("/guardareportemantenimiento")
    public String guardarchequeomantenimientopreventivo(
            @RequestParam Map<String, String> lista,
            @RequestParam("observacion") String observacon) {
        String fecha;
        System.out.println("lista \n" + lista);
        log.info("lista " + lista);
        System.out.println("\n");
        log.info("observacion " + observacon);
        System.out.println("Hola estas en la clase controladormantenimientopreventivo "
                + "en el metodo guardareportemantenimiento");
        System.out.println("###### " + lista.get("codigoMantenimiento"));
        Integer codigomantenimientopreventivo = Integer.parseInt(lista.get("codigoMantenimiento"));
        System.out.println("Codigo mantenimiento: " + codigomantenimientopreventivo);
        System.out.println("Operación " + codigomantenimientopreventivo * 24);
        lista.remove("_csrf");

        lista.remove("codigoMantenimiento");

        mantenimientopreventivo m = new mantenimientopreventivo();

        m.setCodigo(codigomantenimientopreventivo);

        System.out.println("mantenimiento preventivo: " + m);
//        m = mantoservice.buscarmantenimientopreventivo(m);
        System.out.println("mantenimiento preventivo consulta BD: " + m);
        var li = mantoservice.listarmantenimientopreventivo();
        System.out.println("##### li " + li);
        m = mantoservice.buscarmantenimientopreventivo(m);
        System.out.println("##### m " + m);

        Date fecha1 = new Date();
        System.out.println("la fecha1 es: " + fecha1);
        fecha = fecha(fecha1);
        System.out.println("la fecha es: " + fecha);

        List<reporte> reporteactividadeyestado = new ArrayList<>();

        for (Map.Entry<String, String> re : lista.entrySet()) {
            reporte report = new reporte();
            report.setTarea(re.getKey());
            report.setEstado(re.getValue());
            report.setMantenimientopreven(m);
            report.setFecha(fecha);
            reporteactividadeyestado.add(report);
        }

        reporservice.guardareportecompleto(reporteactividadeyestado);

        return "redirect:/";
    }

    /**
     *
     */
    public void fecharegistroreporte() {
        LocalDate ld = LocalDate.now();
        System.out.println("la fecha es: " + ld);

    }

    /**
     *
     * @param fecha
     * @return
     */
    public String fecha(Date fecha) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
        String f = sdf.format(fecha);
        return f;
    }

    /**
     * Genera un reporte de actividades de mantenimiento para un equipo
     * específico.
     *
     * @param e Objeto de tipo equipo que representa el equipo en mantenimiento.
     * @param modelo Modelo de Spring utilizado para pasar datos a la vista.
     * @param m Objeto de tipo mantenimientopreventivo que contiene información
     * del mantenimiento.
     * @param operario Nombre del operario que realizó el mantenimiento.
     * @param codigomantoeq Código del mantenimiento asignado al equipo.
     * @param codenotifier Código del notificador del mantenimiento.
     * @param fecharegistronotificador Fecha de registro del notificador del
     * mantenimiento.
     * @return Retorna la vista "reporte/reporteactividades" con los datos
     * cargados.
     *
     * El método busca el equipo en la base de datos, obtiene su información de
     * mantenimiento, procesa las actividades realizadas y las estructura en un
     * formato adecuado para su presentación en el reporte.
     */
    @GetMapping("/generareporte")
    public String reporte(equipo e,
            Model modelo,
            mantenimientopreventivo m,
            @RequestParam("nombrepersona") String operario,
            @RequestParam("codigomanto") String codigomantoeq,
            @RequestParam("fecha") String fecharegistronotificador
    ) {
        int codigonoti = 0;
        var consultacodigonotificacion = cronoservice.findbuscarcodigonotificacion(fecharegistronotificador, e.getCodigo());

        for (Object[] o : consultacodigonotificacion) {
            log.info("consulta especial: codigo notificación " + o[5]);
            codigonoti = (Integer) o[5];
        }
        log.info("el nombre de la persona es: " + operario);
        log.info("el codigo proveniente es: " + e);
        fecharegistroreporte();
        log.info("*******\nEl EQUIPO ES: " + e + "\n EL MANTENIMIENTO ES: " + m);

        e = equiservice.buscararequipo(e);
        log.info("***** EL EQUIPO BUSCADO ES: \n ======== " + e);
        var equipogeneral = mantoservice.findEquipoCodigo(e.getCodigo());
        for (Object[] o : equipogeneral) {
            log.info("objeto de la lista " + (String) o[0]);
        }
        log.info("Lista de equipos son: \n *****======***** " + equipogeneral);
        for (Object[] eq : equipogeneral) {
            log.info("Equipo son:=====> " + eq.toString());
            for (Object[] o : equipogeneral) {
                log.info("general *** " + o[0]);
            }
        }
        List<Map<String, String>> matris = new ArrayList<>();
        for (Object[] o : equipogeneral) {
            Map<String, String> cro = new HashMap<>();
            cro.put("Tarea", String.valueOf(o[0]));
//            cro.put("Estado", String.valueOf(o[1]));
//            cro.put("Codigo", String.valueOf(o[0]));
            log.info("tamaño: " + cro.size());
            matris.add(cro);
            log.info("matris: " + matris);
        }

        var equipogeneral1 = mantoservice.findEquipoCodigo(e.getCodigo());
        String resultado = equipogeneral1.stream()
                .map(obj -> {
                    Object[] row = (Object[]) obj;
                    return "Tarea: " + row[0];
                })
                .collect(Collectors.joining("\n")); // Combinar todo en un solo String separado por saltos de línea

        log.info(resultado);

        log.info("matriz *** " + matris);
        var listactividades = actservice.listaractividad();
        modelo.addAttribute("actividades", listactividades);
        modelo.addAttribute("actividad", matris);
        modelo.addAttribute("codigomanto", m);
        modelo.addAttribute("nombreoperario", operario);
        modelo.addAttribute("codigomantenimiento", codigomantoeq);
        modelo.addAttribute("codigonotificador", codigonoti);//agregar el codigo del notificador
        modelo.addAttribute("fechanotificador", fecharegistronotificador);
        log.info("lista de actividades: " + listactividades);
        return "reporte/reporteactividades";
    }

    /**
     *
     * @param lista
     * @param observacion
     * @param codigomantenimientopre
     * @return Proviene del formulario listamantenimientopreventivo, la ruta
     * completa es mantenimiento/listamantenimientopreventivo.
     */
    @PostMapping("/guardareportemantenimiento1")
    @ResponseBody
    public String guardarchequeomantenimientopreventivo1(
            @RequestParam Map<String, String> lista,
            @RequestParam("observacion") String observacion,
            @RequestParam("codigomantenimiento") String codigomantenimientopre,
            @RequestParam("cod_notificador") String cn,
            @RequestParam("agendafecha") String agendafecha) {
        String fecha;
        notificador noti = new notificador();
        equipo e = new equipo();
        mantenimientopreventivo m = new mantenimientopreventivo();
        int codigonotifier = Integer.parseInt(cn);
        noti.setCodigo(codigonotifier);
        noti.setEstado(true);
        log.info("Codigo notificador:*** ", cn);
        String observaciondespuesservicio = String.valueOf(lista.get("observaciondespueservicio"));
        Integer codigomantenimientopreventivo = Integer.valueOf(lista.get("codigoMantenimiento"));
        System.out.println("observación despues del servicio : "+observaciondespuesservicio);
        codigomantenimientopreventivo = Integer.valueOf(codigomantenimientopre);
        String observacionservicio = null;
        for (Map.Entry<String, String> ma : lista.entrySet()) {
            log.info("correr: " + ma);
            if (ma.getKey().equals("observaciondespueservicio")) {
                observacionservicio = ma.getValue();
            }
            log.info("==== " + observacionservicio);
        }
        log.info("fuera del for: " + observacionservicio);
        int co = Integer.parseInt(lista.get("codigomantenimiento"));
        log.info("codigo: ====>: " + co);
        lista.remove("_csrf");
        lista.remove("codigoMantenimiento");
        lista.remove("codigomantenimiento");
        lista.remove("observacion");
        lista.remove("cod_notificador");
        lista.remove("agendafecha");
        lista.remove("codemanto");
        lista.remove("observaciondespueservicio");
        m.setCodigo(codigomantenimientopreventivo);
        m = mantoservice.buscarmantenimientopreventivo(m);
        m.setDescripcionservicio(observacion);
        m.setFallareportada("no registra");
        m.setObservaciondespuesdelservicio("ninguna");
        m.setEstadodelmantenimiento(true);
        m.setObservaciondespuesdelservicio(observaciondespuesservicio);
        mantoservice.guardarmantenimientopreventivo(m);
        var li = mantoservice.listarmantenimientopreventivo();
        m = mantoservice.buscarmantenimientopreventivo(m);
        e = m.getCrono().getEquip();
        e = equiservice.buscararequipo(e);
        e.setEstadoreporte(true);
        equiservice.guardarequipo(e);
        noti.setEquip(e);
        noti = notiservice.buscarnotificador(noti);
        noti.setEstado(true);
        log.info("noti: " + noti);
        notiservice.guardarnotificador(noti);
        Date fecha1 = new Date();
        fecha = fecha(fecha1);
        String mesprueba = convertirfechalocaldatetimeastring();
        List<reporte> reporteactividadeyestado = new ArrayList<>();
        for (Map.Entry<String, String> re : lista.entrySet()) {
            reporte report = new reporte();
            report.setTarea(re.getKey());
            report.setEstado(re.getValue());
            report.setMantenimientopreven(m);
            report.setFecha(fecha);
            report.setFechareporte(mesprueba);
            reporteactividadeyestado.add(report);
        }

        reporservice.guardareportecompleto(reporteactividadeyestado);
////    generareportedeactividadesmantenimientopreventivo
//      generareportedeactividadesmantenimientopreventivoexcel(codigomantenimientopreventivo);
        String rutadelreporte = generareportedeactividadesmantenimientopreventivo1(codigomantenimientopreventivo, mesprueba);
        System.out.println("la ruta del reporte es: " + rutadelreporte);
        m = mantoservice.buscarmantenimientopreventivo(m);
        m.setRutadelreporte(rutadelreporte);
        mantoservice.guardarmantenimientopreventivo(m);
//        generareportedeactividadesmantenimientopreventivo1(codigomantenimientopreventivo, mesprueba);
        return "Reporte guardado exitosamente";
    }

    /**
     *
     * @param lista
     * @param observacion
     * @param codigomantenimientopre
     * @return Proviene del formulario listamantenimientopreventivo, la ruta
     * completa es mantenimiento/listamantenimientopreventivo.
     */
    @PostMapping("/guardareportemantenimiento2")
    @ResponseBody
    public String guardarchequeomantenimientopreventivo2(
            @RequestParam Map<String, String> lista,
            @RequestParam("observacion") String observacion,
            @RequestParam("codigomantenimiento") String codigomantenimientopre,
            @RequestParam("cod_notificador") String cn,
            @RequestParam("agendafecha") String agendafecha) {
        String fecha;
        notificador noti = new notificador();
        int codigonotifier = Integer.parseInt(cn);
        noti.setCodigo(codigonotifier);
        noti = notiservice.buscarnotificador(noti);
        log.info("noti " + noti);
        noti.setEstado(true);
        //eliminar la linea 266 por si falla
        equipo e = new equipo();

        notiservice.guardarnotificador(noti);
        log.info("el codigo de notificador es: " + cn + " y la fecha de la agenda es: " + agendafecha);
        log.info("observacion es: " + observacion);
        log.info("lista es: " + lista);
        for (Map.Entry<String, String> listamatris : lista.entrySet()) {
            System.out.println("m: " + listamatris);
        }
        Integer codigomantenimientopreventivo = Integer.valueOf(lista.get("codigoMantenimiento"));
        codigomantenimientopreventivo = Integer.valueOf(codigomantenimientopre);
        log.info("codigomantenimiento: " + codigomantenimientopreventivo);
        log.info("codigomantenimientopreventivo: " + codigomantenimientopre);
        System.out.println("Codigo mantenimiento: " + codigomantenimientopreventivo);
        System.out.println("lista: " + lista);
        System.out.println("Tamaño de la lista: " + lista.size());
        lista.remove("_csrf");
        lista.remove("codigoMantenimiento");
        lista.remove("codigomantenimiento");
        lista.remove("observacion");
        for (Map.Entry<String, String> listamatris : lista.entrySet()) {
            System.out.println("matris despues de eliminar: " + listamatris);
        }
        mantenimientopreventivo m = new mantenimientopreventivo();
        m.setCodigo(codigomantenimientopreventivo);
        m = mantoservice.buscarmantenimientopreventivo(m);
        m.setDescripcionservicio(observacion);
        m.setFallareportada("no registra");
        m.setObservaciondespuesdelservicio("ninguna");
        mantoservice.guardarmantenimientopreventivo(m);
        var li = mantoservice.listarmantenimientopreventivo();
        m = mantoservice.buscarmantenimientopreventivo(m);

        //prueba
        e = m.getCrono().getEquip();
        e.setEstadoreporte(true);
        equiservice.guardarequipo(e);
        System.out.println("equipo ****======: " + e);
        log.info("EQUIPO BUSCANDO ***===== " + e);
        Date fecha1 = new Date();
        fecha = fecha(fecha1);
        String mesprueba = convertirfechalocaldatetimeastring();
        List<reporte> reporteactividadeyestado = new ArrayList<>();
        for (Map.Entry<String, String> re : lista.entrySet()) {
            reporte report = new reporte();
            report.setTarea(re.getKey());
            report.setEstado(re.getValue());
            report.setMantenimientopreven(m);
            report.setFecha(fecha);
            report.setFechareporte(mesprueba);
            reporteactividadeyestado.add(report);
        }
        log.info("** " + reporteactividadeyestado);
        reporservice.guardareportecompleto(reporteactividadeyestado);

////    generareportedeactividadesmantenimientopreventivo
//      generareportedeactividadesmantenimientopreventivoexcel(codigomantenimientopreventivo);
        String rutadelreporte = generareportedeactividadesmantenimientopreventivo1(codigomantenimientopreventivo, mesprueba);
        System.out.println("la ruta del reporte es: " + rutadelreporte);
        return "Reporte guardado exitosamente";
    }

    public String generareportedeactividadesmantenimientopreventivo1(int codigomantenimientopreventivo, String fechareporte) {
        log.info("INICIANDO EL REPORTE PARA PDF");
        log.info("El codigo es: " + codigomantenimientopreventivo);
        // Ruta externa donde guardar el archivo PDF
        String mensaje=null;
        String rutaexterna = "//Users//miguelarcadioarangoluna//Documents/upload/CARPETA/";
        List<Object[]> mante = mantoservice.findmantenimientopreventivo(codigomantenimientopreventivo, fechareporte);
        List<Map<String, String>> manto = new ArrayList<>();
        for (Object[] o : mante) {
            Map<String, String> m = new HashMap<>();
            //m.put("tarea", String.valueOf(o[0]));
            m.put("tarea", (String) (o[0]));
            m.put("estado", (String) o[1]);
            m.put("fechareporte", (String) o[2]);
            m.put("fecha", (String) o[3]);
            m.put("descripcion", (String) o[4]);
            m.put("marca", (String) o[5]);
            m.put("modelo", (String) o[6]);
            m.put("serie", (String) o[7]);
            m.put("inventario", (String) o[8]);
            m.put("nombrepersona", (String) o[9]);
            m.put("cargo", (String) o[10]);
            m.put("tiposervicio", (String) o[11]);
            m.put("periodofrecuencia", (String) o[12]);
            m.put("COLUMN_14", (String) o[13]);
            m.put("fecharegistro", (String) o[14]);
            mensaje = m.put("observacionserviciorealizado",(String) o[15]);
            manto.add(m);
            System.out.println("manto: " + manto);
        }
        System.out.println("mensaje "+mensaje);
        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(manto);
        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("descripcionserviciorealizado", "Servicio funciona correctamente");
        parametros.put("titulo", "Reporte de Mantenimiento");
        // inicia la linea aquí
        
        parametros.put("observacionserviciorealizado",mensaje);
        // termina la linea anterior
        Date fechaactual = new Date();
        parametros.put("fecha", fechaactual);
        String mesprueba = convertirfechalocaldatetimeastring();
        parametros.put("fechahoraminutosegundo", mesprueba);
// Cargar el reporte Jasper
        // InputStream jasperInputStream;
        InputStream rut = getClass().getResourceAsStream(rutaexterna);
        System.out.println("rut: " + rut);
        System.out.println("la ruta es: " + rut);
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportesgenerales/reporte.jasper");
        JasperPrint jasperprint;
        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }
        // Generar el PDF
        byte[] pdfreporte;
        try {
            pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
            System.out.println("pdfreporte: " + Arrays.toString(pdfreporte));
        } catch (JRException e) {
            throw new RuntimeException("Error al exportar el reporte a PDF: " + e.getMessage(), e);
        }
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";
        // Guardar el reporte en un archivo
        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            fos.write(pdfreporte);
            fos.flush();
            System.out.println("Reporte guardado exitosamente en: " + filepath);
            return filepath;
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el archivo PDF: " + e.getMessage(), e);
        }
    }

    /**
     * Guarda el reporte en pdf
     *
     * @param codigomantenimientopreventivo
     * @param fechareporte
     */
    public void generareportedeactividadesmantenimientopreventivo(int codigomantenimientopreventivo, String fechareporte) {
        log.info("INICIANDO EL REPORTE PARA PDF");
        log.info("El codigo es: " + codigomantenimientopreventivo);
        // Ruta externa donde guardar el archivo PDF
        String rutaexterna = "//Users//miguelarcadioarangoluna//Documents/upload/CARPETA/";
        List<Object[]> mante = mantoservice.findmantenimientopreventivo(codigomantenimientopreventivo, fechareporte);
        List<Map<String, String>> manto = new ArrayList<>();
        for (Object[] o : mante) {
            Map<String, String> m = new HashMap<>();
            //m.put("tarea", String.valueOf(o[0]));
            m.put("tarea", (String) (o[0]));
            m.put("estado", (String) o[1]);
            m.put("fechareporte", (String) o[2]);
            m.put("descripcion", (String) o[3]);
            m.put("nombrepersona", (String) o[4]);
            m.put("cargo", (String) o[5]);
            m.put("tiposervicio", (String) o[6]);
            m.put("fecharegistro", (String) o[7]);
            manto.add(m);
        }
        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(manto);
        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("descripcionserviciorealizado", "Servicio funciona correctamente");
        parametros.put("titulo", "Reporte de Mantenimiento");
        Date fechaactual = new Date();
        parametros.put("fecha", fechaactual);
        String mesprueba = convertirfechalocaldatetimeastring();
        parametros.put("fechahoraminutosegundo", mesprueba);
// Cargar el reporte Jasper
        // InputStream jasperInputStream;
        InputStream rut = getClass().getResourceAsStream(rutaexterna);
        System.out.println("rut: " + rut);
        System.out.println("la ruta es: " + rut);
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportepdfprueba/miguelarango.jasper");
        JasperPrint jasperprint;
        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }
        // Generar el PDF
        byte[] pdfreporte;
        try {
            pdfreporte = JasperExportManager.exportReportToPdf(jasperprint);
            System.out.println("pdfreporte: " + Arrays.toString(pdfreporte));
        } catch (JRException e) {
            throw new RuntimeException("Error al exportar el reporte a PDF: " + e.getMessage(), e);
        }
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".pdf";
        // Guardar el reporte en un archivo
        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            fos.write(pdfreporte);
            fos.flush();
            System.out.println("Reporte guardado exitosamente en: " + filepath);

        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el archivo PDF: " + e.getMessage(), e);
        }
    }

    /**
     * @return Metodo para enviar una fecha; este metodo construye fecha tipo
     * localDatetime y lo devuelve en String
     */
    public String convertirfechalocaldatetimeastring() {
        LocalDateTime fecha = LocalDateTime.now();
        Month mes = Month.of(fecha.getMonthValue());
        Year ano = Year.of(fecha.getYear());
        int dia = fecha.getDayOfMonth();
        int hora = fecha.getHour();
        int minuto = fecha.getMinute();
        String conversionmesString = mes.name();
        String conversionanoString = ano.toString();
        String conversiondiaString = String.valueOf(dia);
        String conversionhora = String.valueOf(hora);
        String conversionminuto = String.valueOf(minuto);
        String mescompleto = conversionanoString
                + " " + conversionmesString
                + " " + conversiondiaString
                + " " + conversionhora
                + " " + conversionminuto;
        System.out.println("mes completo: " + mescompleto);
        return mescompleto;
    }

    /**
     *
     * @param lista
     * @param observacion
     * @param codigomantenimientopre
     * @return
     * @throws Exception
     */
    @PostMapping("/ReporteExcel")
    @ResponseBody
    public String guardarchequeomantenimientopreventivo3(
            @RequestParam Map<String, String> lista,
            @RequestParam("observacion") String observacion,
            @RequestParam("codigomantenimiento") String codigomantenimientopre) throws Exception {
        String fecha;
        log.info("observacion es: " + observacion);
        log.info("lista es: " + lista);
        Integer codigomantenimientopreventivo = Integer.valueOf(lista.get("codigoMantenimiento"));
        codigomantenimientopreventivo = Integer.valueOf(codigomantenimientopre);
        log.info("codigomantenimiento: " + codigomantenimientopreventivo);
        log.info("codigomantenimientopreventivo: " + codigomantenimientopre);
        System.out.println("Codigo mantenimiento: " + codigomantenimientopreventivo);
        System.out.println("Tamaño de la lista: " + lista.size());
        lista.remove("_csrf");
        lista.remove("codigoMantenimiento");

        // Guardar los datos en el sistema
        mantenimientopreventivo m = new mantenimientopreventivo();
        m.setCodigo(codigomantenimientopreventivo);
        m = mantoservice.buscarmantenimientopreventivo(m);
        m.setDescripcionservicio(observacion);
        m.setFallareportada("no registra");
        m.setObservaciondespuesdelservicio("ninguna");
        mantoservice.guardarmantenimientopreventivo(m);

        // Generar lista de actividades y estados
        Date fecha1 = new Date();
        fecha = fecha(fecha1);
        List<reporte> reporteactividadeyestado = new ArrayList<>();
        for (Map.Entry<String, String> re : lista.entrySet()) {
            reporte report = new reporte();
            report.setTarea(re.getKey());
            report.setEstado(re.getValue());
            report.setMantenimientopreven(m);
            report.setFecha(fecha);
            reporteactividadeyestado.add(report);
        }
        reporservice.guardareportecompleto(reporteactividadeyestado);

        // **Generar el reporte en Excel**
        // Preparar los datos para el reporte
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("codigoMantenimiento", codigomantenimientopreventivo);
        parameters.put("descripcionServicio", observacion);
        parameters.put("fecha", fecha);
        return "redirect:/";
    }

    //Genera el reporte en Excel
    /**
     *
     * @param codigomantenimientopreventivo
     */
    public void generareportedeactividadesmantenimientopreventivoexcel(int codigomantenimientopreventivo) {
        log.info("INICIANDO EL REPORTE EN EXCEL");

        // Ruta externa donde guardar el archivo Excel
        String rutaexterna = "/Users/miguelarcadioarangoluna/Documents/upload/CARPETA";
        List<Object[]> mante = mantoservice.findmantenimientopreventivo(codigomantenimientopreventivo, "");////arregla esta linea
        List<Map<String, String>> manto = new ArrayList<>();

        // Preparar los datos para el reporte
        for (Object[] o : mante) {
            Map<String, String> m = new HashMap<>();
            m.put("nombrepersona", (String) o[0]);
            m.put("tarea", (String) o[1]);
            m.put("fecha", (String) o[2]);
            m.put("cargo", (String) o[3]);
            m.put("estado", (String) o[4]);
            manto.add(m);
        }

        // Crear la fuente de datos para el reporte
        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(manto);

        // Definir parámetros para el reporte
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("titulo", "Reporte de Mantenimiento");
        Date fechaactual = new Date();
        parametros.put("fecha", fechaactual);
        String mesprueba = convertirfechalocaldatetimeastring();
        parametros.put("fechahoraminutosegundo", mesprueba);

        // Cargar el reporte Jasper
        InputStream jasperInputStream = getClass().getResourceAsStream("/reportepdfprueba/report5_4.jasper");
        JasperPrint jasperprint;
        try {
            jasperprint = JasperFillManager.fillReport(jasperInputStream, parametros, datasource);
        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error al llenar el reporte: " + e.getMessage());
            throw new RuntimeException("Error al llenar el reporte.", e);
        }

        // Exportar el reporte a Excel
        File directorio = new File(rutaexterna);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        String filepath = rutaexterna + "/reporte_" + System.currentTimeMillis() + ".xlsx";

        try ( FileOutputStream fos = new FileOutputStream(filepath)) {
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperprint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(fos));

            // Configuración opcional del exportador
            SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
            config.setOnePagePerSheet(false);  // Todos los datos en una sola hoja
            config.setDetectCellType(true);   // Detectar el tipo de celda automáticamente
            config.setCollapseRowSpan(false); // No colapsar filas combinadas
            exporter.setConfiguration(config);

            exporter.exportReport();
            log.info("Reporte Excel guardado exitosamente en: " + filepath);
        } catch (JRException | IOException e) {
            throw new RuntimeException("Error al exportar el reporte a Excel: " + e.getMessage(), e);
        }
    }

    /**
     *
     * @param m
     * @return
     */
    @GetMapping("/eliminarmantenimientopreventivo")
    public String eliminarmantenimientopreventivoo(mantenimientopreventivo m) {
        log.info("estas en el metodo eliminar mantenimiento preventivo");
        log.info("el codigo a eliminar es: " + m);
        mantoservice.eliminarmantenimientopreventivo(m);
        return "redirect:/listamantenimientopreventivo";
    }

    /**
     *
     * @param m
     * @param modelo
     * @return
     */
    @GetMapping("/editarmantenimientopreventivo/{codigo}")
    public String editmantenimientopreventivo(mantenimientopreventivo m, Model modelo) {
        log.info("metodo editar mantenimientopreventivo " + m);
        m = mantoservice.buscarmantenimientopreventivo(m);
        System.out.println("m " + m);
        var nameoperario = m.getOper().getNombrepersona();
        var namedescripcion = m.getCrono().getEquip().getDescripcion();
        var codigomanto = m.getCrono().getCodigo();
        var listacrono = cronoservice.listarcronograma();//cronoservice.listarcronograma()
        var listaoperario = opeservice.listaoperarios();
        List<Boolean> resultado = listacrono.stream().
                map(r -> r.getRecordarme() >= 3).
                collect(Collectors.toList());
        resultado.forEach(res -> System.out.print("Resultado es: " + res));
        modelo.addAttribute("listacronograma", listacrono);
        modelo.addAttribute("listaoperario", listaoperario);
        modelo.addAttribute("nameoperario", nameoperario);
        modelo.addAttribute("namedescripcion", namedescripcion);
        modelo.addAttribute("codigo", codigomanto);
        modelo.addAttribute("estado", "visualizar");
        return "mantenimiento/formulariomantenimientopreventivo";
    }

    @GetMapping("/asignarmantenimientopreventivo")
    public String programarmantenimientopreventivo(
            @RequestParam("codigoequipo") String codigo,
            @RequestParam("codnotificar") String codigonotificar,
            @RequestParam("fechanotifica") String fechanotifier,
            mantenimientopreventivo mantemientopreventi,
            Model modelo) {

        Integer codigoequipo = Integer.parseInt(codigo);
        equipo e = new equipo();
        e.setCodigo(codigoequipo);
        e = equiservice.buscararequipo(e);
        var listaoperario = opeservice.listaoperarios();
        String nombrenotificador = "novacio";
        String nombre = e.getDescripcion();
        System.out.println("e: " + e);
        System.out.println("nombre: " + nombre);
        System.out.println("codigo equipo: " + e.getCodigo());
        var listanotificador = notiservice.buscardescripoequipocodigocronogramacodigoequipo(codigoequipo);
        System.out.println("listanotificador " + listanotificador);
        log.info("lista " + listanotificador);
        List<Map<String, Object>> listaconsultanotificador = new ArrayList<>();
        List<Object> listam = new ArrayList<>();
        for (Object[] o : listanotificador) {
            Map<String, Object> matrizlistanotificacion = new HashMap<>();
            matrizlistanotificacion.put("namequipo", String.valueOf(o[0].toString()));
            matrizlistanotificacion.put("codigocronograma", String.valueOf(o[1].toString()));
            matrizlistanotificacion.put("codigoequipo", String.valueOf(o[2].toString()));
            matrizlistanotificacion.put("codigonotifier", codigonotificar);
            matrizlistanotificacion.put("codigodate", fechanotifier);
            listam.add(matrizlistanotificacion);
        }
        log.info("listam:\n" + listam);
        String nombrequipo = listam.get(0).toString();
        System.out.println("nombrequipo: " + nombrequipo);
        Map<String, Object> mapahasmap = new HashMap<>();
        for (Object o : listam) {
            Map<String, Object> hm = new HashMap<>();
            hm.put("codigo", o);
            mapahasmap.put("codigo mapahasmap", o);
            System.out.println("hm " + hm);
            System.out.println("mapahasmap " + mapahasmap);
        }
        System.out.println("mapahasmap " + mapahasmap);
        for (Map.Entry<String, Object> en : mapahasmap.entrySet()) {
            System.out.println("en:****===> " + en.getKey());
            log.info("en log.info " + en.getValue());
        }
        String mensaje = String.valueOf(mapahasmap.get("codigo mapahasmap"));
        System.out.println("MENSAJE " + mensaje);

        modelo.addAttribute("matriz", listam);
        modelo.addAttribute("mantenimientopreventivo", mantemientopreventi);
        modelo.addAttribute("listaoperario", listaoperario);
        modelo.addAttribute("nombrenoticator", nombrenotificador);
        modelo.addAttribute("namequipo", e);

        log.info("mensaje recibido " + codigo + " los datos del equipo son: " + e);
        log.info("los datos del codigo es: " + codigo + " y el equipo es: " + e);
        log.info("campos del formulario codigonotificar: " + codigonotificar);
        log.info("campos del formulario fecha: " + fechanotifier);
        return "mantenimiento/formulariomantenimientopreventivo";
    }

    @GetMapping("/asignarmantenimientopreventivo1")
    public String programarmantenimientopreventivo1(garantia g) {
        return "garantia/formulariogarantia";
//        return "mantenimiento/formulariomantenimientopreventivo";
    }

    @GetMapping("/observarreporte/{codigo}")
    public ResponseEntity<Resource> verReporte(mantenimientopreventivo m) {
        System.out.println("mantenimiento: " + m);
        m = mantoservice.buscarmantenimientopreventivo(m);

        String ruta = m.getRutadelreporte();
        try {
            Path path = Paths.get(ruta);
            Resource resource = new UrlResource(path.toUri());

            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_PDF)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

}
