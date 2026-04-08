package laboratorio.util;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import java.awt.Image;
import java.net.URL;

public class IconoUtil {

    private static URL buscarRecurso(String nombreArchivo) {
        String[] rutas = {
            "/laboratorio/recursos/" + nombreArchivo,
            "/laboratorio.recursos/" + nombreArchivo,
            "laboratorio/recursos/" + nombreArchivo,
            "laboratorio.recursos/" + nombreArchivo
        };

        for (String ruta : rutas) {
            URL url = IconoUtil.class.getResource(ruta);
            if (url != null) {
                System.out.println("Recurso encontrado: " + ruta);
                return url;
            }
        }

        System.out.println("No se encontró el recurso: " + nombreArchivo);
        return null;
    }

    public static Image obtenerIconoVentana() {
        URL url = buscarRecurso("logo_64x64.png");
        if (url != null) {
            return new ImageIcon(url).getImage();
        }
        return null;
    }

    public static ImageIcon obtenerLogoEncabezado(int ancho, int alto) {
        URL url = buscarRecurso("logo_128x128.png");
        if (url != null) {
            ImageIcon icono = new ImageIcon(url);
            Image imagenEscalada = icono.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            return new ImageIcon(imagenEscalada);
        }
        return null;
    }

    public static void mostrarErrorSiNoCarga() {
        if (buscarRecurso("logo_64x64.png") == null || buscarRecurso("logo_128x128.png") == null) {
            JOptionPane.showMessageDialog(null,
                    "No se pudieron cargar los logos. Revise la ubicación de los archivos en Source Packages.",
                    "Error de recursos",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}