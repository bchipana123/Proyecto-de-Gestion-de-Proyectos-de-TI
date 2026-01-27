package pe.gob.sunass.inventario_apps.modulo_aplicativos.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "aplicativos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidad que representa un aplicativo institucional SUNASS")
public class Aplicativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del aplicativo", example = "1")
    private Long id;

    @Schema(description = "Nombre del sistema", example = "Sistema de Inventario SUNASS")
    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Schema(description = "Sigla oficial del sistema", example = "SISINV")
    @Column(nullable = false, unique = true, length = 30)
    private String sigla;

    @Schema(description = "Descripción del aplicativo")
    @Column(length = 500)
    private String descripcion;

    @Schema(description = "Área responsable del aplicativo", example = "OTI")
    @Column(nullable = false, length = 100)
    private String areaResponsable;

    @Schema(description = "Responsable de soporte", example = "Equipo SUNASS TI")
    @Column(nullable = false, length = 100)
    private String responsableSoporte;

    @Schema(description = "Tecnología utilizada", example = "Spring Boot")
    @Column(length = 100)
    private String tecnologia;

    @Schema(description = "Ambiente del sistema", example = "PRODUCCION")
    @Column(nullable = false, length = 20)
    private String ambiente;

    @Schema(description = "Indica si el aplicativo está activo", example = "true")
    @Column(nullable = false)
    private boolean activo;

    @Schema(description = "Fecha de registro del aplicativo", example = "2024-01-10")
    @Column(nullable = false)
    private LocalDate fechaRegistro;
}
