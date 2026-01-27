package pe.gob.sunass.inventario_apps.modulo_proyectos.service;

import org.springframework.web.multipart.MultipartFile;
import pe.gob.sunass.inventario_apps.modulo_proyectos.dto.CampoValorRequest;

import java.util.List;

public interface ProyectoCampoValorService {

    void guardarValores(Long proyectoId, List<CampoValorRequest> request);
    void guardarArchivo(Long proyectoId, Long campoFaseId, MultipartFile archivo);
}
