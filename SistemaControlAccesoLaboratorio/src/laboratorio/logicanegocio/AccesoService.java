package laboratorio.logicanegocio;

import laboratorio.accesodatos.AccesoDAO;
import laboratorio.entidades.Acceso;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class AccesoService {

    private AccesoDAO accesoDAO;
    private UsuarioService usuarioService;

    public AccesoService() {
        this.accesoDAO = new AccesoDAO();
        this.usuarioService = new UsuarioService();
    }

    public String registrarEntrada(int idUsuario) {
        if (idUsuario <= 0) {
            return "Error: el ID del usuario debe ser mayor que cero.";
        }

        if (!usuarioService.existeUsuario(idUsuario)) {
            return "Error: el usuario no existe.";
        }

        Acceso accesoAbierto = accesoDAO.buscarAccesoAbiertoPorUsuario(idUsuario);
        if (accesoAbierto != null) {
            return "Error: el usuario ya tiene una entrada registrada sin salida.";
        }

        Acceso nuevoAcceso = new Acceso(idUsuario, LocalDateTime.now(), null);
        boolean guardado = accesoDAO.guardarAcceso(nuevoAcceso);

        if (guardado) {
            return "Entrada registrada correctamente.";
        } else {
            return "Error: no se pudo registrar la entrada.";
        }
    }

    public String registrarSalida(int idUsuario) {
        if (idUsuario <= 0) {
            return "Error: el ID del usuario debe ser mayor que cero.";
        }

        if (!usuarioService.existeUsuario(idUsuario)) {
            return "Error: el usuario no existe.";
        }

        Acceso accesoAbierto = accesoDAO.buscarAccesoAbiertoPorUsuario(idUsuario);
        if (accesoAbierto == null) {
            return "Error: no se puede registrar salida sin una entrada previa.";
        }

        accesoAbierto.setFechaHoraSalida(LocalDateTime.now());
        boolean actualizado = accesoDAO.actualizarAcceso(accesoAbierto);

        if (actualizado) {
            return "Salida registrada correctamente.";
        } else {
            return "Error: no se pudo registrar la salida.";
        }
    }

    public List<Acceso> obtenerHistorialPorUsuario(int idUsuario) {
        return accesoDAO.listarAccesosPorUsuario(idUsuario);
    }

    public String calcularTiempoTotal(int idUsuario) {
        if (idUsuario <= 0) {
            return "Error: el ID del usuario debe ser mayor que cero.";
        }

        if (!usuarioService.existeUsuario(idUsuario)) {
            return "Error: el usuario no existe.";
        }

        List<Acceso> accesos = accesoDAO.listarAccesosPorUsuario(idUsuario);

        if (accesos.isEmpty()) {
            return "El usuario no tiene accesos registrados.";
        }

        long segundosTotales = 0;

        for (Acceso acceso : accesos) {
            if (acceso.getFechaHoraSalida() != null) {
                Duration duracion = Duration.between(
                        acceso.getFechaHoraEntrada(),
                        acceso.getFechaHoraSalida()
                );
                segundosTotales += duracion.getSeconds();
            }
        }

        long horas = segundosTotales / 3600;
        long minutos = (segundosTotales % 3600) / 60;
        long segundos = segundosTotales % 60;

        return "Tiempo total dentro del laboratorio: "
                + horas + " horas, "
                + minutos + " minutos y "
                + segundos + " segundos.";
    }
}