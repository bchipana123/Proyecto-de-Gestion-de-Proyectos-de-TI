package pe.gob.sunass.inventario_apps.modulo_proyectos.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.gob.sunass.inventario_apps.exception.ResourceNotFoundException;
import pe.gob.sunass.inventario_apps.modulo_fases.entity.Fase;
import pe.gob.sunass.inventario_apps.modulo_fases.repository.FaseRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.dto.IntegranteRequest;
import pe.gob.sunass.inventario_apps.modulo_proyectos.dto.ProyectoRequest;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.*;
import pe.gob.sunass.inventario_apps.modulo_proyectos.repository.ProyectoRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.repository.ProyectoUsuarioRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.service.ProyectoService;
import pe.gob.sunass.inventario_apps.modulo_usuarios.entity.Usuario;
import pe.gob.sunass.inventario_apps.modulo_usuarios.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectoServiceImpl implements ProyectoService {

    private final ProyectoRepository proyectoRepository;
    private final ProyectoUsuarioRepository proyectoUsuarioRepository;
    private final UsuarioRepository usuarioRepository;
    private final FaseRepository faseRepository;

    @Override
    @Transactional
    public Proyecto crearProyecto(ProyectoRequest request) {

        // 1️⃣ Obtener fase inicial activa (fase 01)
        Fase faseInicial = faseRepository
                .findFirstByActivaTrueOrderByOrdenAsc()
                .orElseThrow(() ->
                        new ResourceNotFoundException("No existe una fase inicial activa")
                );

        // 2️⃣ Crear proyecto
        Proyecto proyecto = Proyecto.builder()
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .fechaInicio(request.getFechaInicio())
                .generaSoftware(request.getGeneraSoftware())
                .estado(EstadoProyecto.PLANIFICACION)
                .faseActual(faseInicial) // 🔥 CLAVE
                .build();

        proyecto = proyectoRepository.save(proyecto);

        // 3️⃣ Crear integrantes
        if (request.getIntegrantes() != null && !request.getIntegrantes().isEmpty()) {

            List<ProyectoUsuario> integrantes = new ArrayList<>();

            for (IntegranteRequest ir : request.getIntegrantes()) {

                Usuario usuario = usuarioRepository.findById(ir.getUsuarioId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Usuario no encontrado con ID: " + ir.getUsuarioId())
                        );

                ProyectoUsuario pu = ProyectoUsuario.builder()
                        .proyecto(proyecto)
                        .usuario(usuario)
                        .rolEnProyecto(ir.getRolEnProyecto())
                        .fechaAsignacion(LocalDate.now())
                        .build();

                integrantes.add(pu);
            }

            proyectoUsuarioRepository.saveAll(integrantes);
            proyecto.setIntegrantes(integrantes);
        }

        return proyecto;
    }

    @Override
    public List<Proyecto> listarProyectos() {
        return proyectoRepository.findAll();
    }

    @Override
    public Proyecto obtenerPorId(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyecto no encontrado con ID: " + id)
                );
    }

    @Override
    @Transactional
    public void cambiarEstado(Long id, String estado) {
        Proyecto proyecto = obtenerPorId(id);
        proyecto.setEstado(EstadoProyecto.valueOf(estado));
        proyectoRepository.save(proyecto);
    }

    @Override
    @Transactional
    public Proyecto actualizar(Long id, ProyectoRequest request) {

        Proyecto proyecto = obtenerPorId(id);

        proyecto.setNombre(request.getNombre());
        proyecto.setDescripcion(request.getDescripcion());
        proyecto.setFechaInicio(request.getFechaInicio());
        proyecto.setGeneraSoftware(request.getGeneraSoftware());

        return proyectoRepository.save(proyecto);
    }


    @Override
    public Page<Proyecto> listarPaginado(Pageable pageable) {
        return proyectoRepository.findAll(pageable);
    }

}
