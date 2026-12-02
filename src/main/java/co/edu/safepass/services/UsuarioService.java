package co.edu.safepass.services;

import co.edu.safepass.entity.Usuario;
import java.util.List;
import java.util.Optional;

public class UsuarioService {

    public boolean iniciarSesion(String correo, String contrasena) {
        return false;
    }

    public void cerrarSesion(int idUsuario) {
    }

    public Usuario registrar(Usuario usuario) {
        return null;
    }

    public Usuario actualizar(int idUsuario, Usuario usuario) {
        return null;
    }

    public Optional<Usuario> buscarPorId(int idUsuario) {
        return Optional.empty();
    }

    public List<Usuario> listarTodos() {
        return null;
    }

    public void eliminar(int idUsuario) {
    }
}
