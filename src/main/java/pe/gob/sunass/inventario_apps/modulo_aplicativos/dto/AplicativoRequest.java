package pe.gob.sunass.inventario_apps.modulo_aplicativos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos necesarios para registrar o actualizar un aplicativo")
public class AplicativoRequest {

    @Schema(description = "Nombre oficial del aplicativo")
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no debe superar los 100 caracteres")
    private String nombre;

    @Schema(description = "Sigla corta del aplicativo")
    @NotBlank(message = "La sigla es obligatoria")
    @Size(max = 30, message = "La sigla no debe superar los 30 caracteres")
    private String sigla;

    @Schema(description = "Descripción funcional del aplicativo")
    @Size(max = 500, message = "La descripción no debe superar los 500 caracteres")
    private String descripcion;

    @Schema(description = "Área responsable del sistema")
    @NotBlank(message = "El área responsable es obligatoria")
    private String areaResponsable;

    @Schema(description = "Encargado del soporte técnico")
    @NotBlank(message = "El responsable de soporte es obligatorio")
    private String responsableSoporte;

    @Schema(description = "Tecnología principal utilizada")
    private String tecnologia;

    @Schema(description = "Ambiente del aplicativo")
    @NotBlank(message = "El ambiente es obligatorio")
    private String ambiente;
}
