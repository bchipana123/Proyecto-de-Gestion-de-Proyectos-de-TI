package pe.gob.sunass.inventario_apps.modulo_proyectos.dto;

import lombok.*;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.RolEnProyecto;

import javax.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IntegranteRequest {

    @NotNull
    private Long usuarioId;

    @NotNull
    private RolEnProyecto rolEnProyecto;
}
