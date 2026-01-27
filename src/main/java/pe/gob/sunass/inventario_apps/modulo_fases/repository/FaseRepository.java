package pe.gob.sunass.inventario_apps.modulo_fases.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.gob.sunass.inventario_apps.modulo_fases.entity.Fase;

import java.util.List;
import java.util.Optional;

public interface FaseRepository extends JpaRepository<Fase, Long> {

    Optional<Fase> findFirstByActivaTrueOrderByOrdenAsc();
}
