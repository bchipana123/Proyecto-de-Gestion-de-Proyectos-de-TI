package pe.gob.sunass.inventario_apps.modulo_proyectos.dto;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CampoValorArchivoRequest {

    private Long campoFaseId;
    private MultipartFile archivo;
}
