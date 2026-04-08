package laboratorio.presentacion;

import laboratorio.entidades.Acceso;
import laboratorio.entidades.Usuario;
import laboratorio.logicanegocio.AccesoService;
import laboratorio.logicanegocio.UsuarioService;

import java.util.List;
import java.util.Scanner;

public class MenuConsola {

    private Scanner scanner;
    private UsuarioService usuarioService;
    private AccesoService accesoService;

    public MenuConsola() {
        scanner = new Scanner(System.in);
        usuarioService = new UsuarioService();
        accesoService = new AccesoService();
    }

    public void iniciar() {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarUsuario();
                    break;
                case 2:
                    consultarUsuarios();
                    break;
                case 3:
                    eliminarUsuario();
                    break;
                case 4:
                    registrarEntrada();
                    break;
                case 5:
                    registrarSalida();
                    break;
                case 6:
                    mostrarHistorialPorUsuario();
                    break;
                case 7:
                    mostrarTiempoTotalPorUsuario();
                    break;
                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

            System.out.println();
        } while (opcion != 8);
    }

    public void mostrarMenu() {
        System.out.println("===== SISTEMA DE CONTROL DE ACCESO A LABORATORIO =====");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Consultar usuarios");
        System.out.println("3. Eliminar usuario");
        System.out.println("4. Registrar entrada al laboratorio");
        System.out.println("5. Registrar salida del laboratorio");
        System.out.println("6. Mostrar historial de accesos por usuario");
        System.out.println("7. Mostrar tiempo total dentro del laboratorio");
        System.out.println("8. Salir");
    }

    private void registrarUsuario() {
        System.out.println("----- REGISTRAR USUARIO -----");
        int id = leerEntero("Ingrese el ID: ");
        System.out.print("Ingrese el nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el rol (Estudiante/Docente): ");
        String rol = scanner.nextLine();

        String resultado = usuarioService.registrarUsuario(id, nombre, rol);
        System.out.println(resultado);
    }

    private void consultarUsuarios() {
        System.out.println("----- LISTA DE USUARIOS -----");
        List<Usuario> usuarios = usuarioService.listarUsuarios();

        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }

        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    private void eliminarUsuario() {
        System.out.println("----- ELIMINAR USUARIO -----");
        int id = leerEntero("Ingrese el ID del usuario a eliminar: ");

        String resultado = usuarioService.eliminarUsuario(id);
        System.out.println(resultado);
    }

    private void registrarEntrada() {
        System.out.println("----- REGISTRAR ENTRADA -----");
        int idUsuario = leerEntero("Ingrese el ID del usuario: ");

        String resultado = accesoService.registrarEntrada(idUsuario);
        System.out.println(resultado);
    }

    private void registrarSalida() {
        System.out.println("----- REGISTRAR SALIDA -----");
        int idUsuario = leerEntero("Ingrese el ID del usuario: ");

        String resultado = accesoService.registrarSalida(idUsuario);
        System.out.println(resultado);
    }

    private void mostrarHistorialPorUsuario() {
        System.out.println("----- HISTORIAL DE ACCESOS -----");
        int idUsuario = leerEntero("Ingrese el ID del usuario: ");

        Usuario usuario = usuarioService.buscarUsuarioPorId(idUsuario);
        if (usuario == null) {
            System.out.println("Error: el usuario no existe.");
            return;
        }

        List<Acceso> accesos = accesoService.obtenerHistorialPorUsuario(idUsuario);

        System.out.println("Usuario: " + usuario.getNombre() + " (" + usuario.getRol() + ")");

        if (accesos.isEmpty()) {
            System.out.println("No hay accesos registrados para este usuario.");
            return;
        }

        for (Acceso acceso : accesos) {
            System.out.println(acceso);
        }
    }

    private void mostrarTiempoTotalPorUsuario() {
        System.out.println("----- TIEMPO TOTAL EN LABORATORIO -----");
        int idUsuario = leerEntero("Ingrese el ID del usuario: ");

        Usuario usuario = usuarioService.buscarUsuarioPorId(idUsuario);
        if (usuario == null) {
            System.out.println("Error: el usuario no existe.");
            return;
        }

        System.out.println("Usuario: " + usuario.getNombre() + " (" + usuario.getRol() + ")");
        System.out.println(accesoService.calcularTiempoTotal(idUsuario));
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = Integer.parseInt(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número entero válido.");
            }
        }
    }
}