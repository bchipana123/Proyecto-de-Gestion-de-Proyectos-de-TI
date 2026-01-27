package pe.gob.sunass.inventario_apps.modulo_usuarios.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidad que representa un usuario del sistema")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del usuario")
    private Long id;

    @Schema(description = "Nombre de usuario para login")
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @JsonIgnore
    @Schema(description = "Contraseña encriptada")
    @Column(nullable = false)
    private String password;

    @Schema(description = "Nombre completo del usuario")
    @Column(name = "nombre_completo", nullable = false)
    private String nombreCompleto;

    @Schema(description = "Correo electrónico")
    @Column(nullable = false, unique = true)
    private String email;

    @Schema(description = "Rol del usuario en el sistema")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;

    @Schema(description = "Indica si el usuario está activo")
    @Column(nullable = false)
    private boolean activo;
}
