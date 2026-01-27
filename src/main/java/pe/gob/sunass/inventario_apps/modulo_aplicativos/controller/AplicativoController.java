package pe.gob.sunass.inventario_apps.modulo_aplicativos.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.dto.AplicativoRequest;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.entity.Aplicativo;
import pe.gob.sunass.inventario_apps.exception.ErrorResponse;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.service.AplicativoService;

import javax.validation.Valid;
import java.util.List;

@Tag(name = "Aplicativos", description = "Gestión de aplicativos institucionales SUNASS")
@RestController
@RequestMapping("/aplicativos")
@RequiredArgsConstructor
public class AplicativoController {

    private final AplicativoService aplicativoService;

    @Operation(summary = "Listar aplicativos", description = "Obtiene todos los aplicativos registrados")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente"),
            @ApiResponse(
                    responseCode = "401",
                    description = "No autorizado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping
    public ResponseEntity<List<Aplicativo>> listar() {
        return ResponseEntity.ok(aplicativoService.listarAplicativos());
    }

    @Operation(summary = "Obtener aplicativo por ID", description = "Busca un aplicativo específico por su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Aplicativo encontrado"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aplicativo no encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "No autorizado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Aplicativo> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(aplicativoService.obtenerPorId(id));
    }

    @Operation(summary = "Registrar aplicativo", description = "Crea un nuevo aplicativo en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Aplicativo creado correctamente"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "No autorizado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<Aplicativo> registrar(@Valid @RequestBody AplicativoRequest request) {
        Aplicativo creado = aplicativoService.registrarAplicativo(request);
        return ResponseEntity.ok(creado);
    }

    @Operation(summary = "Actualizar aplicativo", description = "Actualiza los datos del aplicativo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Aplicativo actualizado"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aplicativo no encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Aplicativo> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody AplicativoRequest request
    ) {
        return ResponseEntity.ok(aplicativoService.actualizarAplicativo(id, request));
    }

    @Operation(summary = "Cambiar estado", description = "Activa o desactiva un aplicativo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estado actualizado"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aplicativo no encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstado(@PathVariable Long id, @RequestParam boolean activo) {
        aplicativoService.cambiarEstado(id, activo);
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Eliminar aplicativo", description = "Elimina un aplicativo por su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Aplicativo eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Aplicativo no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAplicativo(@PathVariable Long id){
        aplicativoService.eliminarAplicativo(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/paginado")
    public Page<Aplicativo> listarPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        return aplicativoService.listarPaginado(pageable);
    }

}
