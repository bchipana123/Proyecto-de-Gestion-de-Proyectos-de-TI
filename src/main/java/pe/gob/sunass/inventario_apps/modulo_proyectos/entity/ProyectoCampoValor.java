package pe.gob.sunass.inventario_apps.modulo_proyectos.entity;

import lombok.*;
import pe.gob.sunass.inventario_apps.modulo_fases.entity.CampoFase;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "proyecto_campo_valor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProyectoCampoValor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Proyecto al que pertenece
    @ManyToOne
    @JoinColumn(name = "proyecto_id", nullable = false)
    private Proyecto proyecto;

    // Campo definido por el admin
    @ManyToOne
    @JoinColumn(name = "campo_fase_id", nullable = false)
    private CampoFase campoFase;

    // Valor ingresado (texto / fecha / combo)
    @Column(length = 2000)
    private String valorTexto;

    // Si es archivo (guardas ruta o nombre)
    private String valorArchivo;

    private LocalDate fechaRegistro;
}
