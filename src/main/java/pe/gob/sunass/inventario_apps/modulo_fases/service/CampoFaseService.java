package pe.gob.sunass.inventario_apps.modulo_fases.service;

import pe.gob.sunass.inventario_apps.modulo_fases.dto.CampoFaseRequest;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.CampoFaseResponse;

import java.util.List;

public interface CampoFaseService {

    CampoFaseResponse crear(Long faseId, CampoFaseRequest request);

    List<CampoFaseResponse> listarPorFase(Long faseId);
}
