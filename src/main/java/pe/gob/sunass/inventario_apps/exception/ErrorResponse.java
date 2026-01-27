package pe.gob.sunass.inventario_apps.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "Estructura de respuesta para errores de la API")
public class ErrorResponse {

    @Schema(description = "Mensaje descriptivo del error")
    private String mensaje;
}
