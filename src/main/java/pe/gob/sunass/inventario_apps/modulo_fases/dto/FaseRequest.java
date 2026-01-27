package pe.gob.sunass.inventario_apps.modulo_fases.dto;

import lombok.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FaseRequest {

    @NotBlank
    private String nombre;

    @NotNull
    private Integer orden;
}
