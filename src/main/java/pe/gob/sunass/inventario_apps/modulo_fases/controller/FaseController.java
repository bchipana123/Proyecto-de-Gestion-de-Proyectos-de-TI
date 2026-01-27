package pe.gob.sunass.inventario_apps.modulo_fases.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.FaseRequest;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.FaseResponse;
import pe.gob.sunass.inventario_apps.modulo_fases.service.FaseService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/fases")
@RequiredArgsConstructor
@Validated
public class FaseController {

    private final FaseService faseService;

    @Operation(
            summary = "Crear Fase",
            description = "Crea la Fase del Proyecto"
    )
    @PostMapping
    public ResponseEntity<FaseResponse> crear(@Valid @RequestBody FaseRequest request) {
        return ResponseEntity.status(201).body(faseService.crear(request));
    }

    @Operation(
            summary = "Listar Fase",
            description = "Lista la Fase del proyecto"
    )
    @GetMapping
    public ResponseEntity<List<FaseResponse>> listar() {
        return ResponseEntity.ok(faseService.listar());
    }

    @Operation(
            summary = "Busca por Id de la Fase",
            description = "Valida la busqueda de la informacion de la Fase"
    )
    @GetMapping("/{id}")
    public ResponseEntity<FaseResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(faseService.obtenerPorId(id));
    }

    @Operation(
            summary = "Actualizar Fase",
            description = "Actualiza las fase del proyecto"
    )
    @PutMapping("/{id}")
    public ResponseEntity<FaseResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody FaseRequest request) {

        return ResponseEntity.ok(faseService.actualizar(id, request));
    }

    @Operation(
            summary = "Cambiar estado de la Fase",
            description = "Cambia el estado de la Fase del Proyecto"
    )
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstado(
            @PathVariable Long id,
            @RequestParam boolean activa
    ) {
        faseService.cambiarEstado(id, activa);
        return ResponseEntity.ok().build();
    }

}
