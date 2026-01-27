package pe.gob.sunass.inventario_apps.modulo_proyectos.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import pe.gob.sunass.inventario_apps.modulo_proyectos.dto.ProyectoRequest;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.Proyecto;
import pe.gob.sunass.inventario_apps.modulo_proyectos.service.ProyectoService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@RequiredArgsConstructor
@Validated
public class ProyectoController {

    private final ProyectoService proyectoService;

    @Operation(
            summary = "Crear el proyecto",
            description = "Crea el proyecto"
    )
    @PostMapping
    public ResponseEntity<Proyecto> crearProyecto(@Valid @RequestBody ProyectoRequest request) {
        Proyecto proyecto = proyectoService.crearProyecto(request);
        return ResponseEntity.ok(proyecto);
    }

    @Operation(
            summary = "Lista los proyectos",
            description = "Lista los proyectos"
    )
    @GetMapping
    public ResponseEntity<List<Proyecto>> listarProyectos() {
        return ResponseEntity.ok(proyectoService.listarProyectos());
    }

    @Operation(
            summary = "Obtener por Id del Proyecto",
            description = "Obtener por Id del proyecto"
    )
    @GetMapping("/{id}")
    public ResponseEntity<Proyecto> obtenerProyecto(@PathVariable Long id) {
        return ResponseEntity.ok(proyectoService.obtenerPorId(id));
    }

    @Operation(
            summary = "Cambiar el estado del Proyecto",
            description = "Cambia el estado del Proyecto"
    )
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstado(@PathVariable Long id, @RequestParam String estado) {
        proyectoService.cambiarEstado(id, estado);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Actualizar el Proyecto",
            description = "Actualizar el proyecto"
    )
    @PutMapping("/{id}")
    public ResponseEntity<Proyecto> actualizar(@PathVariable Long id, @Valid @RequestBody ProyectoRequest request) {
        return ResponseEntity.ok(proyectoService.actualizar(id, request));
    }

    @Operation(
            summary = "Pagina del Proyecto",
            description = "Paginado del proyecto"
    )
    @GetMapping("/paginado")
    public ResponseEntity<Page<Proyecto>> listarPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        return ResponseEntity.ok(proyectoService.listarPaginado(pageable));
    }
}
