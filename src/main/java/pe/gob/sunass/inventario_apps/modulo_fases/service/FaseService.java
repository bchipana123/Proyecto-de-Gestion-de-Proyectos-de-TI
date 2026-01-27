package pe.gob.sunass.inventario_apps.modulo_fases.service;

import pe.gob.sunass.inventario_apps.modulo_fases.dto.FaseRequest;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.FaseResponse;

import java.util.List;

public interface FaseService {

    FaseResponse crear(FaseRequest request);

    List<FaseResponse> listar();

    FaseResponse obtenerPorId(Long id);

    FaseResponse actualizar(Long id, FaseRequest request);

    void cambiarEstado(Long id, boolean activa);
}
