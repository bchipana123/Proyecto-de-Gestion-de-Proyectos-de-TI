package pe.gob.sunass.inventario_apps.modulo_aplicativos.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.dto.AplicativoRequest;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.entity.Aplicativo;
import pe.gob.sunass.inventario_apps.exception.ResourceNotFoundException;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.repository.AplicativoRepository;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.service.AplicativoService;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AplicativoServiceImpl implements AplicativoService {

    private final AplicativoRepository aplicativoRepository;

    @Override
    public Aplicativo registrarAplicativo(AplicativoRequest request) {

        Aplicativo aplicativo = new Aplicativo();
        aplicativo.setNombre(request.getNombre());
        aplicativo.setSigla(request.getSigla());
        aplicativo.setDescripcion(request.getDescripcion());
        aplicativo.setAreaResponsable(request.getAreaResponsable());
        aplicativo.setResponsableSoporte(request.getResponsableSoporte());
        aplicativo.setTecnologia(request.getTecnologia());
        aplicativo.setAmbiente(request.getAmbiente());

        aplicativo.setActivo(true); // regla de negocio
        aplicativo.setFechaRegistro(LocalDate.now());

        return aplicativoRepository.save(aplicativo);
    }

    @Override
    public List<Aplicativo> listarAplicativos() {
        return aplicativoRepository.findAll();
    }

    @Override
    public Aplicativo obtenerPorId(Long id) {
        return aplicativoRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Aplicativo no encontrado"));
    }

    @Override
    public Aplicativo actualizarAplicativo(Long id, AplicativoRequest request) {

        Aplicativo existente = obtenerPorId(id);

        existente.setNombre(request.getNombre());
        existente.setSigla(request.getSigla());
        existente.setDescripcion(request.getDescripcion());
        existente.setAreaResponsable(request.getAreaResponsable());
        existente.setResponsableSoporte(request.getResponsableSoporte());
        existente.setTecnologia(request.getTecnologia());
        existente.setAmbiente(request.getAmbiente());

        return aplicativoRepository.save(existente);
    }


    @Override
    public void cambiarEstado(Long id, boolean activo) {
        Aplicativo aplicativo = obtenerPorId(id);
        aplicativo.setActivo(activo);
        aplicativoRepository.save(aplicativo);
    }

    @Override
    public void eliminarAplicativo(Long id) {
        Aplicativo aplicativo = aplicativoRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Aplicativo no encontrado con id: "+id));

        aplicativoRepository.delete(aplicativo);
    }


    @Override
    public Page<Aplicativo> listarPaginado(Pageable pageable) {
        return aplicativoRepository.findAll(pageable);
    }
}
