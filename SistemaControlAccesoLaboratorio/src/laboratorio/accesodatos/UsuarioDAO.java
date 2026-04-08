package laboratorio.accesodatos;

import laboratorio.entidades.Usuario;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private final String archivo = "usuarios.txt";

    public UsuarioDAO() {
        crearArchivoSiNoExiste();
    }

    private void crearArchivoSiNoExiste() {
        try {
            File file = new File(archivo);
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo de usuarios: " + e.getMessage());
        }
    }

    public boolean guardarUsuario(Usuario usuario) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true))) {
            bw.write(usuario.getId() + "|" + usuario.getNombre() + "|" + usuario.getRol());
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar usuario: " + e.getMessage());
            return false;
        }
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split("\\|");

                if (partes.length == 3) {
                    int id = Integer.parseInt(partes[0]);
                    String nombre = partes[1];
                    String rol = partes[2];

                    usuarios.add(new Usuario(id, nombre, rol));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer usuarios: " + e.getMessage());
        }

        return usuarios;
    }

    public Usuario buscarPorId(int idBuscado) {
        List<Usuario> usuarios = listarUsuarios();

        for (Usuario usuario : usuarios) {
            if (usuario.getId() == idBuscado) {
                return usuario;
            }
        }

        return null;
    }

    public boolean eliminarUsuario(int idBuscado) {
        List<Usuario> usuarios = listarUsuarios();
        boolean eliminado = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Usuario usuario : usuarios) {
                if (usuario.getId() != idBuscado) {
                    bw.write(usuario.getId() + "|" + usuario.getNombre() + "|" + usuario.getRol());
                    bw.newLine();
                } else {
                    eliminado = true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }

        return eliminado;
    }
}