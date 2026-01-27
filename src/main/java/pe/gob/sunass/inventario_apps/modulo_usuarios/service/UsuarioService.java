package pe.gob.sunass.inventario_apps.modulo_usuarios.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.gob.sunass.inventario_apps.modulo_usuarios.dto.UsuarioRequest;
import pe.gob.sunass.inventario_apps.modulo_usuarios.entity.Usuario;

import java.util.List;

public interface UsuarioService {

    Usuario registrarUsuario(UsuarioRequest request);
    Usuario validarCredenciales(String username, String password);

    List<Usuario> listarUsuario();

    Usuario obtenerPorIdUsuario(Long id);


    Usuario actualizarUsuario(Long id, UsuarioRequest request);

    void cambiarEstado(Long id, boolean estado);


    Page<Usuario> listarPaginado(Pageable pageable);


}
