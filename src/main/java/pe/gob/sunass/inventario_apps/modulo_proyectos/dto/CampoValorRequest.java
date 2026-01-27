package pe.gob.sunass.inventario_apps.modulo_proyectos.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CampoValorRequest {

    private Long campoFaseId;
    private String valorTexto;
}
