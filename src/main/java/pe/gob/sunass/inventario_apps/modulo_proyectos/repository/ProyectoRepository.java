package pe.gob.sunass.inventario_apps.modulo_proyectos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.Proyecto;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
}
