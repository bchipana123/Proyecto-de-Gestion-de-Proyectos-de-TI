package pe.gob.sunass.inventario_apps.modulo_fases.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CampoFaseResponse {

    private Long id;
    private String nombre;
    private String tipoCampo;
    private boolean obligatorio;
    private Integer orden;
}
