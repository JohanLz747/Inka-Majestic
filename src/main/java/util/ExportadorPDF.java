/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

public class ExportadorPDF implements IExportablePDF {

    @Override
    public File exportarComprobante(ComprobantePago comprobante, String textoDetalle, File archivoDestino) throws Exception {
        if (archivoDestino == null) {
            throw new IllegalArgumentException("Debe indicar una ruta de destino para el PDF.");
        }

        File destinoFinal = archivoDestino;
        if (!destinoFinal.getName().toLowerCase().endsWith(".pdf")) {
            destinoFinal = new File(destinoFinal.getAbsolutePath() + ".pdf");
        }

        String contenido = (textoDetalle != null && !textoDetalle.isBlank())
                ? textoDetalle
                : generarTextoDesdeComprobante(comprobante);

        byte[] pdfBytes = construirPdf(contenido);

        try (BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(destinoFinal))) {
            out.write(pdfBytes);
            out.flush();
        }

        return destinoFinal;
    }

    private String generarTextoDesdeComprobante(ComprobantePago c) {
        if (c == null) {
            return "INKA MAJESTIC HOTELS & SUITES\nComprobante sin información.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("INKA MAJESTIC HOTELS & SUITES\n");
        sb.append("Comprobante: ").append(c.getNumero()).append("\n");
        sb.append("Fecha: ").append(c.getFecha()).append("\n");
        if (c.getReserva() != null) {
            sb.append("Reserva: ").append(c.getReserva().getNumero()).append("\n");
            if (c.getReserva().getHuesped() != null) {
                sb.append("Huésped: ").append(c.getReserva().getHuesped().getNombreCompleto()).append("\n");
            }
            if (c.getReserva().getHabitacion() != null) {
                sb.append("Habitación: ").append(c.getReserva().getHabitacion().getNumero()).append("\n");
            }
        }
        sb.append("-----------------------------------------\n");
        sb.append(String.format("Subtotal Hospedaje: S/ %.2f%n", c.getSubtotalHospedaje()));
        sb.append(String.format("Subtotal Consumos:  S/ %.2f%n", c.getSubtotalConsumos()));
        sb.append(String.format("Descuento:         -S/ %.2f%n", c.getDescuento()));
        sb.append(String.format("IGV:                S/ %.2f%s%n", c.getIgv(), c.isExonerado() ? " (EXONERADO)" : ""));
        sb.append(String.format("TOTAL A PAGAR:      S/ %.2f%n", c.getTotal()));
        sb.append("Forma de pago: ").append(c.getFormaPago()).append("\n");
        return sb.toString();
    }

    private byte[] construirPdf(String texto) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (String linea : texto.replace("\r", "").split("\n")) {
            lineas.add(escaparTextoPdf(normalizarCaracteres(linea)));
        }

        StringBuilder stream = new StringBuilder();
        stream.append("BT\n");
        stream.append("/F1 11 Tf\n");
        stream.append("50 740 Td\n");
        stream.append("15 TL\n");

        for (int i = 0; i < lineas.size(); i++) {
            if (i == 0) {
                stream.append("(").append(lineas.get(i)).append(") Tj\n");
            } else {
                stream.append("T* (").append(lineas.get(i)).append(") Tj\n");
            }
        }
        stream.append("ET\n");

        byte[] contenidoBytes = stream.toString().getBytes(StandardCharsets.ISO_8859_1);
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        List<Integer> offsets = new ArrayList<>();

        escribirAscii(buffer, "%PDF-1.4\n");

        offsets.add(buffer.size());
        escribirAscii(buffer, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        offsets.add(buffer.size());
        escribirAscii(buffer, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

        offsets.add(buffer.size());
        escribirAscii(buffer, "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] "
                + "/Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>\nendobj\n");

        offsets.add(buffer.size());
        escribirAscii(buffer, "4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Courier >>\nendobj\n");

        offsets.add(buffer.size());
        escribirAscii(buffer, "5 0 obj\n<< /Length " + contenidoBytes.length + " >>\nstream\n");
        buffer.write(contenidoBytes);
        escribirAscii(buffer, "\nendstream\nendobj\n");

        int xrefPos = buffer.size();
        escribirAscii(buffer, "xref\n0 " + (offsets.size() + 1) + "\n");
        escribirAscii(buffer, "0000000000 65535 f \n");
        for (int offset : offsets) {
            escribirAscii(buffer, String.format("%010d 00000 n %n", offset));
        }

        escribirAscii(buffer, "trailer\n<< /Size " + (offsets.size() + 1) + " /Root 1 0 R >>\n");
        escribirAscii(buffer, "startxref\n" + xrefPos + "\n%%EOF\n");

        return buffer.toByteArray();
    }

    private void escribirAscii(ByteArrayOutputStream out, String valor) throws IOException {
        out.write(valor.getBytes(StandardCharsets.ISO_8859_1));
    }

    private String escaparTextoPdf(String texto) {
        return texto.replace("\\", "\\\\")
                .replace("(", "\\(")
                .replace(")", "\\)");
    }

    private String normalizarCaracteres(String texto) {
        return texto
                .replace('á', 'a').replace('é', 'e').replace('í', 'i').replace('ó', 'o').replace('ú', 'u')
                .replace('Á', 'A').replace('É', 'E').replace('Í', 'I').replace('Ó', 'O').replace('Ú', 'U')
                .replace('ñ', 'n').replace('Ñ', 'N');
    }
}