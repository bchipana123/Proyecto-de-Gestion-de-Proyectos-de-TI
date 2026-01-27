package pe.gob.sunass.inventario_apps.modulo_fases.entity;

import lombok.*;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.Proyecto;

import javax.persistence.*;

@Entity
@Table(name = "fase_proyecto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FaseProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Proyecto proyecto;

    @ManyToOne
    private Fase fase;

    private boolean completada;
}
