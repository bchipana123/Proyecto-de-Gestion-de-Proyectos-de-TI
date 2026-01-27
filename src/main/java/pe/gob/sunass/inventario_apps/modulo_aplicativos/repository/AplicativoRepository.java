package pe.gob.sunass.inventario_apps.modulo_aplicativos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.gob.sunass.inventario_apps.modulo_aplicativos.entity.Aplicativo;

@Repository
public interface AplicativoRepository extends JpaRepository<Aplicativo, Long> {


}
