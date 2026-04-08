package laboratorio.util;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import laboratorio.entidades.Acceso;
import laboratorio.entidades.Usuario;

import java.io.FileOutputStream;
import java.util.List;

public class PdfExporter {

    public static void exportarReporteUsuario(String rutaArchivo, Usuario usuario, List<Acceso> accesos, String tiempoTotal) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(rutaArchivo));
        document.open();

        Font tituloFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.DARK_GRAY);
        Font subtituloFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, BaseColor.BLUE);
        Font textoFont = new Font(Font.FontFamily.HELVETICA, 11, Font.NORMAL, BaseColor.BLACK);

        Paragraph titulo = new Paragraph("Reporte de Acceso a Laboratorio", tituloFont);
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.setSpacingAfter(20f);
        document.add(titulo);

        document.add(new Paragraph("Información del Usuario", subtituloFont));
        document.add(new Paragraph("ID: " + usuario.getId(), textoFont));
        document.add(new Paragraph("Nombre: " + usuario.getNombre(), textoFont));
        document.add(new Paragraph("Rol: " + usuario.getRol(), textoFont));
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("Historial de Accesos", subtituloFont));
        document.add(Chunk.NEWLINE);

        PdfPTable tabla = new PdfPTable(3);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{2.5f, 2.5f, 2.5f});
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(15f);

        PdfPCell c1 = new PdfPCell(new Phrase("ID Usuario"));
        PdfPCell c2 = new PdfPCell(new Phrase("Entrada"));
        PdfPCell c3 = new PdfPCell(new Phrase("Salida"));

        c1.setHorizontalAlignment(Element.ALIGN_CENTER);
        c2.setHorizontalAlignment(Element.ALIGN_CENTER);
        c3.setHorizontalAlignment(Element.ALIGN_CENTER);

        tabla.addCell(c1);
        tabla.addCell(c2);
        tabla.addCell(c3);

        for (Acceso acceso : accesos) {
            tabla.addCell(String.valueOf(acceso.getIdUsuario()));
            tabla.addCell(acceso.getFechaHoraEntrada().toString());
            tabla.addCell(acceso.getFechaHoraSalida() == null ? "Pendiente" : acceso.getFechaHoraSalida().toString());
        }

        document.add(tabla);

        document.add(new Paragraph("Tiempo Total", subtituloFont));
        document.add(new Paragraph(tiempoTotal, textoFont));

        document.close();
    }
}