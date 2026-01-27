package pe.gob.sunass.inventario_apps.modulo_proyectos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import pe.gob.sunass.inventario_apps.modulo_proyectos.dto.CampoValorRequest;
import pe.gob.sunass.inventario_apps.modulo_proyectos.service.ProyectoCampoValorService;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@RequiredArgsConstructor
public class ProyectoCampoValorController {

    private final ProyectoCampoValorService service;

    @PostMapping("/{id}/campos")
    public ResponseEntity<Void> guardarCampos(@PathVariable Long id, @RequestBody List<CampoValorRequest> request) {

        service.guardarValores(id, request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/campos/archivo")
    public ResponseEntity<Void> subirArchivoCampo(
            @PathVariable Long id,
            @RequestParam Long campoFaseId,
            @RequestParam MultipartFile archivo) {

        service.guardarArchivo(id, campoFaseId, archivo);
        return ResponseEntity.ok().build();
    }

}
