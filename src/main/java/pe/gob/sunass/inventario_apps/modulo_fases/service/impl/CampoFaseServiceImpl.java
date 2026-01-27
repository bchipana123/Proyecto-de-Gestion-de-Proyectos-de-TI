package pe.gob.sunass.inventario_apps.modulo_fases.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.gob.sunass.inventario_apps.exception.ResourceNotFoundException;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.CampoFaseRequest;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.CampoFaseResponse;
import pe.gob.sunass.inventario_apps.modulo_fases.entity.*;
import pe.gob.sunass.inventario_apps.modulo_fases.repository.CampoFaseRepository;
import pe.gob.sunass.inventario_apps.modulo_fases.repository.FaseRepository;
import pe.gob.sunass.inventario_apps.modulo_fases.service.CampoFaseService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CampoFaseServiceImpl implements CampoFaseService {

    private final CampoFaseRepository campoFaseRepository;
    private final FaseRepository faseRepository;

    @Override
    public CampoFaseResponse crear(Long faseId, CampoFaseRequest request) {

        Fase fase = faseRepository.findById(faseId)
                .orElseThrow(() -> new ResourceNotFoundException("Fase no encontrada"));

        CampoFase campo = CampoFase.builder()
                .nombre(request.getNombre())
                .tipoCampo(TipoCampo.valueOf(request.getTipoCampo()))
                .obligatorio(request.getObligatorio())
                .orden(request.getOrden())
                .fase(fase)
                .build();

        return mapToResponse(campoFaseRepository.save(campo));
    }

    @Override
    public List<CampoFaseResponse> listarPorFase(Long faseId) {
        return campoFaseRepository.findByFaseIdOrderByOrdenAsc(faseId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private CampoFaseResponse mapToResponse(CampoFase campo) {
        return CampoFaseResponse.builder()
                .id(campo.getId())
                .nombre(campo.getNombre())
                .tipoCampo(campo.getTipoCampo().name())
                .obligatorio(campo.isObligatorio())
                .orden(campo.getOrden())
                .build();
    }
}
