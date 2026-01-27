package pe.gob.sunass.inventario_apps.modulo_fases.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.gob.sunass.inventario_apps.exception.ResourceNotFoundException;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.FaseRequest;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.FaseResponse;
import pe.gob.sunass.inventario_apps.modulo_fases.entity.Fase;
import pe.gob.sunass.inventario_apps.modulo_fases.repository.FaseRepository;
import pe.gob.sunass.inventario_apps.modulo_fases.service.FaseService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FaseServiceImpl implements FaseService {

    private final FaseRepository faseRepository;

    @Override
    public FaseResponse crear(FaseRequest request) {

        Fase fase = Fase.builder()
                .nombre(request.getNombre())
                .orden(request.getOrden())
                .activa(true)
                .build();

        return mapToResponse(faseRepository.save(fase));
    }

    @Override
    public List<FaseResponse> listar() {
        return faseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public FaseResponse obtenerPorId(Long id) {
        return mapToResponse(
                faseRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Fase no encontrada"))
        );
    }

    @Override
    public FaseResponse actualizar(Long id, FaseRequest request) {

        Fase fase = faseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fase no encontrada"));

        fase.setNombre(request.getNombre());
        fase.setOrden(request.getOrden());

        return mapToResponse(faseRepository.save(fase));
    }

    @Override
    public void cambiarEstado(Long id, boolean activa) {

        Fase fase = faseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fase no encontrada"));

        fase.setActiva(activa);
        faseRepository.save(fase);
    }


    private FaseResponse mapToResponse(Fase fase) {
        return FaseResponse.builder()
                .id(fase.getId())
                .nombre(fase.getNombre())
                .orden(fase.getOrden())
                .activa(fase.isActiva())
                .build();
    }
}
