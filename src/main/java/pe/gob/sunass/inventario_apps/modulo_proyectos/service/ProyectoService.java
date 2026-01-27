package pe.gob.sunass.inventario_apps.modulo_proyectos.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.gob.sunass.inventario_apps.modulo_proyectos.dto.ProyectoRequest;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.Proyecto;

import java.util.List;

public interface ProyectoService {

    Proyecto crearProyecto(ProyectoRequest request);

    List<Proyecto> listarProyectos();

    Proyecto obtenerPorId(Long id);

    void cambiarEstado(Long id, String estado);

    Proyecto actualizar (Long id, ProyectoRequest request);

    Page<Proyecto> listarPaginado(Pageable pageable);

}
