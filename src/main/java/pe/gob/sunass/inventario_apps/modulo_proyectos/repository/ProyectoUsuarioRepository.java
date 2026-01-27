package pe.gob.sunass.inventario_apps.modulo_proyectos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.ProyectoUsuario;

public interface ProyectoUsuarioRepository extends JpaRepository<ProyectoUsuario, Long> {
}
