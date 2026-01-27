package pe.gob.sunass.inventario_apps.modulo_usuarios.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.gob.sunass.inventario_apps.modulo_usuarios.dto.UsuarioRequest;
import pe.gob.sunass.inventario_apps.modulo_usuarios.entity.Usuario;
import pe.gob.sunass.inventario_apps.exception.ResourceNotFoundException;
import pe.gob.sunass.inventario_apps.modulo_usuarios.repository.UsuarioRepository;
import pe.gob.sunass.inventario_apps.modulo_usuarios.service.UsuarioService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Usuario registrarUsuario(UsuarioRequest request) {

        Usuario usuario = new Usuario();
        usuario.setUsername(request.getUsername());
        usuario.setNombreCompleto(request.getNombreCompleto());
        usuario.setEmail(request.getEmail());
        usuario.setRol(request.getRol());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setActivo(true);

        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario validarCredenciales(String username, String password) {

        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no existe"));

        if (!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        if (!usuario.isActivo()) {
            throw new RuntimeException("Usuario inactivo");
        }

        return usuario;
    }

    @Override
    public List<Usuario> listarUsuario() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario obtenerPorIdUsuario(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }

    @Override
    public Usuario actualizarUsuario(Long id, UsuarioRequest request) {


        Usuario usuario = obtenerPorIdUsuario(id);
        usuario.setUsername(request.getUsername());
        usuario.setNombreCompleto(request.getNombreCompleto());
        usuario.setEmail(request.getEmail());
        usuario.setRol(request.getRol());

        // SOLO cambia password si llega uno nuevo
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        return usuarioRepository.save(usuario);

    }



    @Override
    public void cambiarEstado(Long id, boolean activo) {
        Usuario usuario = obtenerPorIdUsuario(id);
        usuario.setActivo(activo);
        usuarioRepository.save(usuario);
    }

    @Override
    public Page<Usuario> listarPaginado(Pageable pageable) {
        return usuarioRepository.findAll(pageable);
    }

}
