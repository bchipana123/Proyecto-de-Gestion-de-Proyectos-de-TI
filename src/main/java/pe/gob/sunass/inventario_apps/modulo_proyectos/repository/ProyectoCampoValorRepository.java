package pe.gob.sunass.inventario_apps.modulo_proyectos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.gob.sunass.inventario_apps.modulo_proyectos.entity.ProyectoCampoValor;

import java.util.List;

public interface ProyectoCampoValorRepository
        extends JpaRepository<ProyectoCampoValor, Long> {

    List<ProyectoCampoValor> findByProyectoId(Long proyectoId);
}
