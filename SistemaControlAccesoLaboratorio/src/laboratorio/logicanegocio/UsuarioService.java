package laboratorio.logicanegocio;

import laboratorio.accesodatos.UsuarioDAO;
import laboratorio.entidades.Usuario;

import java.util.List;

public class UsuarioService {

    private UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public String registrarUsuario(int id, String nombre, String rol) {
        if (id <= 0) {
            return "Error: el ID debe ser mayor que cero.";
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            return "Error: el nombre no puede estar vacío.";
        }

        if (rol == null || rol.trim().isEmpty()) {
            return "Error: el rol no puede estar vacío.";
        }

        rol = rol.trim();

        if (!rol.equalsIgnoreCase("Estudiante") && !rol.equalsIgnoreCase("Docente")) {
            return "Error: el rol debe ser Estudiante o Docente.";
        }

        if (usuarioDAO.buscarPorId(id) != null) {
            return "Error: ya existe un usuario con ese ID.";
        }

        nombre = nombre.trim();
        rol = capitalizarRol(rol);

        Usuario usuario = new Usuario(id, nombre, rol);
        boolean guardado = usuarioDAO.guardarUsuario(usuario);

        if (guardado) {
            return "Usuario registrado correctamente.";
        } else {
            return "Error: no se pudo registrar el usuario.";
        }
    }

    public List<Usuario> listarUsuarios() {
        return usuarioDAO.listarUsuarios();
    }

    public Usuario buscarUsuarioPorId(int id) {
        return usuarioDAO.buscarPorId(id);
    }

    public String eliminarUsuario(int id) {
        Usuario usuario = usuarioDAO.buscarPorId(id);

        if (usuario == null) {
            return "Error: no existe un usuario con ese ID.";
        }

        boolean eliminado = usuarioDAO.eliminarUsuario(id);

        if (eliminado) {
            return "Usuario eliminado correctamente.";
        } else {
            return "Error: no se pudo eliminar el usuario.";
        }
    }

    public boolean existeUsuario(int id) {
        return usuarioDAO.buscarPorId(id) != null;
    }

    private String capitalizarRol(String rol) {
        rol = rol.toLowerCase();

        if (rol.equals("estudiante")) {
            return "Estudiante";
        } else if (rol.equals("docente")) {
            return "Docente";
        }

        return rol;
    }
}