/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.File;
import modelo.entidades.ComprobantePago;

public interface IExportablePDF {
    File exportarComprobante(ComprobantePago comprobante, String textoDetalle, File archivoDestino) throws Exception;
}