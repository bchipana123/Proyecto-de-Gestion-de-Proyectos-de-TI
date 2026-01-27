package pe.gob.sunass.inventario_apps.modulo_fases.entity;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "campos_fase")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CampoFase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre; // Ej: "Documento de inicio"

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoCampo tipoCampo;

    @Column(nullable = false)
    private boolean obligatorio;

    @Column(nullable = false)
    private Integer orden;

    @ManyToOne
    @JoinColumn(name = "fase_id", nullable = false)
    private Fase fase;
}
