package pe.gob.sunass.inventario_apps.modulo_fases.entity;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "fases")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Fase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre; // Fase 01 - Inicio

    @Column(nullable = false)
    private Integer orden; // 1,2,3,...

    @Column(nullable = false)
    private boolean activa;
}
