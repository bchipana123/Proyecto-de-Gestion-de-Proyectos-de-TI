package pe.gob.sunass.inventario_apps.modulo_fases.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.CampoFaseRequest;
import pe.gob.sunass.inventario_apps.modulo_fases.dto.CampoFaseResponse;
import pe.gob.sunass.inventario_apps.modulo_fases.service.CampoFaseService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/fases/{faseId}/campos")
@RequiredArgsConstructor
public class CampoFaseController {

    private final CampoFaseService campoFaseService;


    @Operation(
            summary = "Crear campo",
            description = "Crea el campo de la Fase"
    )
    @PostMapping
    public ResponseEntity<CampoFaseResponse> crearCampo(@PathVariable Long faseId, @Valid @RequestBody CampoFaseRequest request) {

        return ResponseEntity.status(201)
                .body(campoFaseService.crear(faseId, request));
    }

    @Operation(
            summary = "Listar campos",
            description = "Lista los campos del campo Fase"
    )
    @GetMapping
    public ResponseEntity<List<CampoFaseResponse>> listarCampos(@PathVariable Long faseId) {

        return ResponseEntity.ok(campoFaseService.listarPorFase(faseId));
    }
}
