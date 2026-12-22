package util;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.ComprobantePago;

public class ExportadorComprobantePDF implements IExportablePDF {

    @Override
    public File exportarComprobante(ComprobantePago comprobante, String textoDetalle, File archivoDestino) throws Exception {
        if (archivoDestino == null) {
            throw new IllegalArgumentException("Debe indicar un archivo destino.");
        }
        String ruta = archivoDestino.getAbsolutePath();
        if (!ruta.toLowerCase().endsWith(".pdf")) {
            archivoDestino = new File(ruta + ".pdf");
        }

        String contenidoTexto = (textoDetalle != null && !textoDetalle.isBlank())
                ? textoDetalle
                : construirTextoDesdeComprobante(comprobante);

        byte[] pdfBytes = generarBytesPdf(contenidoTexto);

        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(archivoDestino))) {
            bos.write(pdfBytes);
            bos.flush();
        }
        return archivoDestino;
    }

    private String construirTextoDesdeComprobante(ComprobantePago c) {
        if (c == null) {
            return "INKA MAJESTIC HOTELS & SUITES\nComprobante sin datos.";
        }
        return "INKA MAJESTIC HOTELS & SUITES\n"
                + "Comprobante Nro: " + c.getNumero() + "\n"
                + "Fecha: " + c.getFecha() + "\n"
                + "Subtotal Hospedaje: S/ " + String.format("%.2f", c.getSubtotalHospedaje()) + "\n"
                + "Subtotal Consumos: S/ " + String.format("%.2f", c.getSubtotalConsumos()) + "\n"
                + "Descuento: -S/ " + String.format("%.2f", c.getDescuento()) + "\n"
                + "IGV: S/ " + String.format("%.2f", c.getIgv()) + (c.isExonerado() ? " (EXONERADO)" : "") + "\n"
                + "TOTAL: S/ " + String.format("%.2f", c.getTotal()) + "\n"
                + "Forma de pago: " + c.getFormaPago();
    }

    private byte[] generarBytesPdf(String texto) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (String lineaRaw : texto.replace("\r", "").split("\n")) {
            lineas.add(escaparPdf(limpiarAcentosBasicos(lineaRaw)));
        }

        StringBuilder streamContent = new StringBuilder();
        streamContent.append("BT\n");
        streamContent.append("/F1 11 Tf\n");
        streamContent.append("50 750 Td\n");
        streamContent.append("15 TL\n");

        for (int i = 0; i < lineas.size(); i++) {
            if (i == 0) {
                streamContent.append("(").append(lineas.get(i)).append(") Tj\n");
            } else {
                streamContent.append("T* (").append(lineas.get(i)).append(") Tj\n");
            }
        }
        streamContent.append("ET\n");

        byte[] contentBytes = streamContent.toString().getBytes(StandardCharsets.ISO_8859_1);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        List<Integer> offsets = new ArrayList<>();

        writeAscii(out, "%PDF-1.4\n");

        // Objeto 1: Catalog
        offsets.add(out.size());
        writeAscii(out, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        // Objeto 2: Pages
        offsets.add(out.size());
        writeAscii(out, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

        // Objeto 3: Page (Carta / A4 vertical)
        offsets.add(out.size());
        writeAscii(out, "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] "
                + "/Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>\nendobj\n");

        // Objeto 4: Font
        offsets.add(out.size());
        writeAscii(out, "4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Courier >>\nendobj\n");

        // Objeto 5: Stream
        offsets.add(out.size());
        writeAscii(out, "5 0 obj\n<< /Length " + contentBytes.length + " >>\nstream\n");
        out.write(contentBytes);
        writeAscii(out, "\nendstream\nendobj\n");

        int xrefOffset = out.size();
        writeAscii(out, "xref\n0 " + (offsets.size() + 1) + "\n");
        writeAscii(out, "0000000000 65535 f \n");
        for (int offset : offsets) {
            writeAscii(out, String.format("%010d 00000 n \n", offset));
        }

        writeAscii(out, "trailer\n<< /Size " + (offsets.size() + 1) + " /Root 1 0 R >>\n");
        writeAscii(out, "startxref\n" + xrefOffset + "\n%%EOF\n");

        return out.toByteArray();
    }

    private void writeAscii(ByteArrayOutputStream out, String s) throws IOException {
        out.write(s.getBytes(StandardCharsets.ISO_8859_1));
    }

    private String escaparPdf(String s) {
        return s.replace("\\", "\\\\")
                .replace("(", "\\(")
                .replace(")", "\\)");
    }

    private String limpiarAcentosBasicos(String s) {
        return s.replace('á', 'a').replace('é', 'e').replace('í', 'i').replace('ó', 'o').replace('ú', 'u')
                .replace('Á', 'A').replace('É', 'E').replace('Í', 'I').replace('Ó', 'O').replace('Ú', 'U')
                .replace('ñ', 'n').replace('Ñ', 'N');
    }
}