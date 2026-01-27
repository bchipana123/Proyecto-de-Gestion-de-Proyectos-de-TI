package pe.gob.sunass.inventario_apps.modulo_proyectos.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import pe.gob.sunass.inventario_apps.modulo_usuarios.entity.Usuario;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "proyecto_usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// Tabla Intermedia
public class ProyectoUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "proyecto_id")
    private Proyecto proyecto;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    private RolEnProyecto rolEnProyecto;

    private LocalDate fechaAsignacion;
}
