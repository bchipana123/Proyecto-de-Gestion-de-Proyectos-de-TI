package pe.gob.sunass.inventario_apps.modulo_proyectos.entity;


import lombok.*;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.entity.Aplicativo;
import pe.gob.sunass.inventario_apps.modulo_fases.entity.Fase;
import pe.gob.sunass.inventario_apps.modulo_usuarios.entity.Usuario;
import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "proyectos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    @Enumerated(EnumType.STRING)
    private EstadoProyecto estado;
    // PLANIFICACION, EN_PROCESO, FINALIZADO

    @ManyToOne
    @JoinColumn(name = "lider_usuario_id")
    private Usuario lider;

    @Column(nullable = false)
    private boolean generaSoftware;

    @ManyToOne
    @JoinColumn(name = "aplicativo_id", nullable = true)
    private Aplicativo aplicativo;

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private java.util.List<ProyectoUsuario> integrantes;

    @ManyToOne
    @JoinColumn(name = "fase_id", nullable = false)
    private Fase faseActual;

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<ProyectoCampoValor> valoresCampos;


}
