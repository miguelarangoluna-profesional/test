package gmao.clinica.web;

import gmao.clinica.domain.equipo;
import gmao.clinica.domain.uploadfile;
import gmao.clinica.service.equiposervice;
import gmao.clinica.service.uploadfileservice;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;




@Controller
@Slf4j
public class controladorupload {

    private static final String RUTA_CARPETA = "//Users//miguelarcadioarangoluna//Documents/upload/";

    private static final String ruta_carpeta = "src//main//resources//static/archivos/";

    @Autowired
    private equiposervice equiservice;

    @Autowired
    private uploadfileservice uploadfileservi;


    @PostMapping("/subirupload1")
    private String addupload(
            @RequestParam("ruta") MultipartFile archivo,
            uploadfile subir,
            @RequestParam("seleccionequipo") String selectequipo) {
        try {
            System.out.println("======>");
//            uploadfileservi.guardarfile(subir);
            subir.setNamefile(archivo.getOriginalFilename());
            equipo e = new equipo();
            e.setCodigo(Integer.valueOf(selectequipo));
            e = equiservice.buscararequipo(e);
            subir.setListaequipo(e);
            System.out.println("equipo es: "+e);
            Path path = Paths.get(RUTA_CARPETA + subir.getNamefile());
            
            System.out.println("el objeto upload es: "+subir);
            System.out.println("el path es: " + path);
            uploadfileservi.guardarfile(subir);
            
            System.out.println("el archivo es: " + subir);
            
            //Muesta el path
            System.out.println("el path es: " + path);
            // Copiar el archivo al directorio de almacenamiento
            Files.copy(archivo.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            return "redirect:/listararchivos";
        } catch (IOException e) {
            return "redirect:/listararchivos";
        }

    }

    
    
    @GetMapping("/listararchivos")
    public String listararchivos(Model modelo, uploadfile uf) {
        var listafile = uploadfileservi.listarchivo();
        modelo.addAttribute("listafile", listafile);
        return "documentosequipos/listafilequipos";
    }

    @GetMapping("/subirarchivos")
    private String addupload1(uploadfile subirarchivo) {
        return "redirect:/listararchivos";
    }

    @PostMapping("/subirupload")
    public ResponseEntity<String> addsubirarchivos(
            @RequestParam("ruta") MultipartFile archivo, 
            uploadfile subir) {
        try {
            // Obtener el nombre del archivo original
            System.out.println("subir: " + subir);
            String fileName = archivo.getOriginalFilename();
            String rutaarchivo = archivo.getName();
            subir.setRutafile(rutaarchivo);
            System.out.println("La informacion del archivo es: " + subir);
            String nombreruta = archivo.getOriginalFilename();
            System.out.println("El nombre de la ruta es: " + nombreruta);
            // Obtener la ruta absoluta para guardar el archivo
            Path path = Paths.get(RUTA_CARPETA + fileName);
            subir.setRutafile(path.toString());
            uploadfileservi.guardarfile(subir);
            System.out.println("el archivo es: " + subir);
            //Muesta el path
            System.out.println("el path es: " + path);
            // Copiar el archivo al directorio de almacenamiento
            Files.copy(archivo.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            return new ResponseEntity<>("Archivo '" + fileName + "' subido exitosamente", HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>("Error al subir el archivo", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/editararchivo/{codigo}")
    public String editarfile(uploadfile uf, Model modelo) {
        var listafile = uploadfileservi.encontrararchivo(uf);
        modelo.addAttribute("uploadfile", listafile);
        return "documentosequipos/formularioarchivosequipos";
    }

    @GetMapping("/agregararchivo")
    public String addarchivo(uploadfile uf, Model modelo) {
        var listequipo = equiservice.listarequipo();
        modelo.addAttribute("listaequipo", listequipo);
        return "documentosequipos/formularioarchivosequipos";
//        return "redirect:/subirarchivos";
    }

    @GetMapping("/eliminararchivo")
    public String eliminarchivo(uploadfile uf) {
        uploadfileservi.eliminar(uf);
        return "redirect:/listararchivos";
    }

    @GetMapping("/verarchivo")
    public String seefile(uploadfile uf, Model modelo) {
        System.out.println("llega al controlador con el nombre : gmao.clinica.web//controladorupload.java");
        System.out.println("el codigo del archivo es: " + uf.getCodigo());
        uf = uploadfileservi.encontrararchivo(uf);
        System.out.println("el objeto es: "+uf);
        System.out.println("el nombre del archivo es: "+uf.getNamefile());
        Path filepath = Paths.get(uf.getRutafile());
        System.out.println("imprime: " + filepath.toAbsolutePath());
        System.out.println("nombre del archivo: " + uf.getNamefile());
        System.out.println("ruta del archivo: "+uf.getRutafile());
        modelo.addAttribute("archivo", uf);
        return "documentosequipos/verarchivos";
    }

    @GetMapping("/volver")
    public String devolver() {
        return "redirect:/listararchivos";
    }
    
    

}
