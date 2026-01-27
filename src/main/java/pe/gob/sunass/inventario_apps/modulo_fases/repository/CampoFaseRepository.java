package pe.gob.sunass.inventario_apps.modulo_fases.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.gob.sunass.inventario_apps.modulo_fases.entity.CampoFase;

import java.util.List;

public interface CampoFaseRepository extends JpaRepository<CampoFase, Long> {

    List<CampoFase> findByFaseIdOrderByOrdenAsc(Long faseId);
}
