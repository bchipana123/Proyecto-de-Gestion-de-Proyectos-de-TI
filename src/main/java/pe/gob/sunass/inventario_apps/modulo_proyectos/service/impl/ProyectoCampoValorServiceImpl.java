package pe.gob.sunass.inventario_apps.modulo_proyectos.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pe.gob.sunass.inventario_apps.exception.ResourceNotFoundException;
import pe.gob.sunass.inventario_apps.modulo_fases.entity.CampoFase;
import pe.gob.sunass.inventario_apps.modulo_fases.repository.CampoFaseRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.dto.CampoValorRequest;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.Proyecto;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.ProyectoCampoValor;
import pe.gob.sunass.inventario_apps.modulo_proyectos.repository.ProyectoCampoValorRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.repository.ProyectoRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.service.ProyectoCampoValorService;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectoCampoValorServiceImpl
        implements ProyectoCampoValorService {

    private final ProyectoRepository proyectoRepository;
    private final CampoFaseRepository campoFaseRepository;
    private final ProyectoCampoValorRepository valorRepository;

    @Override
    public void guardarValores(Long proyectoId,
                               List<CampoValorRequest> request) {

        Proyecto proyecto = proyectoRepository.findById(proyectoId)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));

        for (CampoValorRequest r : request) {

            CampoFase campo = campoFaseRepository.findById(r.getCampoFaseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Campo no encontrado"));

            ProyectoCampoValor valor = ProyectoCampoValor.builder()
                    .proyecto(proyecto)
                    .campoFase(campo)
                    .valorTexto(r.getValorTexto())
                    .fechaRegistro(LocalDate.now())
                    .build();

            valorRepository.save(valor);
        }
    }

    @Override
    public void guardarArchivo(Long proyectoId,
                               Long campoFaseId,
                               MultipartFile archivo) {

        Proyecto proyecto = proyectoRepository.findById(proyectoId)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));

        CampoFase campo = campoFaseRepository.findById(campoFaseId)
                .orElseThrow(() -> new ResourceNotFoundException("Campo no encontrado"));

        // 📂 Ruta simple
        String ruta = "uploads/proyecto_" + proyectoId;
        File carpeta = new File(ruta);
        if (!carpeta.exists()) carpeta.mkdirs();

        String nombreArchivo = campo.getNombre().replace(" ", "_")
                + "_" + archivo.getOriginalFilename();

        Path path = Paths.get(ruta, nombreArchivo);

        try {
            Files.write(path, archivo.getBytes());
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar archivo");
        }

        ProyectoCampoValor valor = ProyectoCampoValor.builder()
                .proyecto(proyecto)
                .campoFase(campo)
                .valorArchivo(path.toString())
                .fechaRegistro(LocalDate.now())
                .build();

        valorRepository.save(valor);
    }

}
