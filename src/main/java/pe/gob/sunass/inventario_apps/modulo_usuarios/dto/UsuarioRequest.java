package pe.gob.sunass.inventario_apps.modulo_usuarios.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pe.gob.sunass.inventario_apps.modulo_usuarios.entity.Rol;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequest {

    @NotBlank(message = "Username obligatorio")
    private String username;

    @NotBlank(message = "Password obligatorio")
    private String password;

    @NotBlank(message = "Nombre completo obligatorio")
    private String nombreCompleto;

    @Email(message = "Email inválido")
    @NotBlank(message = "Email obligatorio")
    private String email;

    @NotNull(message = "Rol obligatorio")
    private Rol rol; // ADMIN / CONSULTA

}
