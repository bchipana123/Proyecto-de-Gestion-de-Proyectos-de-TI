package pe.gob.sunass.inventario_apps.modulo_fases.dto;

import lombok.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CampoFaseRequest {

    @NotBlank
    private String nombre;

    @NotNull
    private String tipoCampo;

    @NotNull
    private Boolean obligatorio;

    @NotNull
    private Integer orden;
}
