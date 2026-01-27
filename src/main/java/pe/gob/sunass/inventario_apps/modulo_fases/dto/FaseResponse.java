package pe.gob.sunass.inventario_apps.modulo_fases.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FaseResponse {

    private Long id;
    private String nombre;
    private Integer orden;
    private boolean activa;
}
