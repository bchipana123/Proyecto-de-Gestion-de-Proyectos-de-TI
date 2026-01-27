package pe.gob.sunass.inventario_apps.modulo_aplicativos.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.dto.AplicativoRequest;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.entity.Aplicativo;

import java.util.List;

public interface AplicativoService {

    Aplicativo registrarAplicativo(AplicativoRequest request);

    List<Aplicativo> listarAplicativos();

    Aplicativo obtenerPorId(Long id);

    Aplicativo actualizarAplicativo(Long id, AplicativoRequest request);

    void cambiarEstado(Long id, boolean activo);

    void eliminarAplicativo(Long id);


    Page<Aplicativo> listarPaginado(Pageable pageable);




}
