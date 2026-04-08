package laboratorio.accesodatos;

import laboratorio.entidades.Acceso;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AccesoDAO {

    private final String archivo = "accesos.txt";

    public AccesoDAO() {
        crearArchivoSiNoExiste();
    }

    private void crearArchivoSiNoExiste() {
        try {
            File file = new File(archivo);
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo de accesos: " + e.getMessage());
        }
    }

    public boolean guardarAcceso(Acceso acceso) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true))) {
            bw.write(
                acceso.getIdUsuario() + "|" +
                acceso.getFechaHoraEntrada() + "|" +
                (acceso.getFechaHoraSalida() == null ? "" : acceso.getFechaHoraSalida())
            );
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar acceso: " + e.getMessage());
            return false;
        }
    }

    public List<Acceso> listarAccesos() {
        List<Acceso> accesos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split("\\|", -1);

                if (partes.length == 3) {
                    int idUsuario = Integer.parseInt(partes[0]);
                    LocalDateTime entrada = LocalDateTime.parse(partes[1]);
                    LocalDateTime salida = partes[2].isEmpty() ? null : LocalDateTime.parse(partes[2]);

                    accesos.add(new Acceso(idUsuario, entrada, salida));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer accesos: " + e.getMessage());
        }

        return accesos;
    }

    public List<Acceso> listarAccesosPorUsuario(int idUsuarioBuscado) {
        List<Acceso> accesosUsuario = new ArrayList<>();
        List<Acceso> accesos = listarAccesos();

        for (Acceso acceso : accesos) {
            if (acceso.getIdUsuario() == idUsuarioBuscado) {
                accesosUsuario.add(acceso);
            }
        }

        return accesosUsuario;
    }

    public Acceso buscarAccesoAbiertoPorUsuario(int idUsuarioBuscado) {
        List<Acceso> accesos = listarAccesos();

        for (int i = accesos.size() - 1; i >= 0; i--) {
            Acceso acceso = accesos.get(i);
            if (acceso.getIdUsuario() == idUsuarioBuscado && acceso.estaAbierto()) {
                return acceso;
            }
        }

        return null;
    }

    public boolean actualizarAcceso(Acceso accesoActualizado) {
        List<Acceso> accesos = listarAccesos();
        boolean actualizado = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Acceso acceso : accesos) {
                if (!actualizado
                        && acceso.getIdUsuario() == accesoActualizado.getIdUsuario()
                        && acceso.getFechaHoraEntrada().equals(accesoActualizado.getFechaHoraEntrada())
                        && acceso.getFechaHoraSalida() == null) {

                    bw.write(
                        accesoActualizado.getIdUsuario() + "|" +
                        accesoActualizado.getFechaHoraEntrada() + "|" +
                        (accesoActualizado.getFechaHoraSalida() == null ? "" : accesoActualizado.getFechaHoraSalida())
                    );
                    bw.newLine();
                    actualizado = true;
                } else {
                    bw.write(
                        acceso.getIdUsuario() + "|" +
                        acceso.getFechaHoraEntrada() + "|" +
                        (acceso.getFechaHoraSalida() == null ? "" : acceso.getFechaHoraSalida())
                    );
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error al actualizar acceso: " + e.getMessage());
            return false;
        }

        return actualizado;
    }
}
