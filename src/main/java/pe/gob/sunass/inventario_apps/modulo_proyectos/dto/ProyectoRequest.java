package pe.gob.sunass.inventario_apps.modulo_proyectos.dto;

import lombok.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProyectoRequest {

    @NotBlank
    @Size(max = 150)
    private String nombre;

    @Size(max = 500)
    private String descripcion;

    @NotNull
    private LocalDate fechaInicio;

    @NotNull
    private Boolean generaSoftware;

    private Long aplicativoId;

    private List<IntegranteRequest> integrantes;

}
