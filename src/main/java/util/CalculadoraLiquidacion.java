/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author Nocturno
 */

import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;
import modelo.entidades.Habitacion;
import modelo.entidades.Huesped;
import util.descuentos.DescClienteFrecuente;
import util.descuentos.DescRegular;
import util.descuentos.DescVIP;
import util.descuentos.IDescuentoHotel;

public class CalculadoraLiquidacion {

    public static class LiquidacionResultado {
        public final double subtotalHospedaje;
        public final double subtotalConsumos;
        public final double subtotal;
        public final double descuento;
        public final double baseImponible;
        public final double igv;
        public final boolean exoneradoIgv;
        public final double total;

        public LiquidacionResultado(double subtotalHospedaje, double subtotalConsumos, double subtotal,
                                    double descuento, double baseImponible, double igv,
                                    boolean exoneradoIgv, double total) {
            this.subtotalHospedaje = subtotalHospedaje;
            this.subtotalConsumos = subtotalConsumos;
            this.subtotal = subtotal;
            this.descuento = descuento;
            this.baseImponible = baseImponible;
            this.igv = igv;
            this.exoneradoIgv = exoneradoIgv;
            this.total = total;
        }
    }

    public static boolean esTemporadaAlta(LocalDate fecha) {
        Month mes = fecha.getMonth();
        return mes == Month.JUNE || mes == Month.JULY || mes == Month.AUGUST || mes == Month.SEPTEMBER;
    }

    public static double calcularSubtotalHospedaje(Habitacion habitacion, LocalDate fechaIngreso, LocalDate fechaSalida) {
        if (!fechaSalida.isAfter(fechaIngreso)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de ingreso");
        }
        double totalHospedaje = 0.0;
        LocalDate noche = fechaIngreso;
        while (noche.isBefore(fechaSalida)) {
            totalHospedaje += habitacion.calcularCostoNoche(esTemporadaAlta(noche));
            noche = noche.plusDays(1);
        }
        return redondear(totalHospedaje);
    }

    public static IDescuentoHotel resolverDescuento(Huesped huesped) {
        if (huesped == null || huesped.getCategoria() == null) {
            return new DescRegular();
        }
        return switch (huesped.getCategoria().trim().toUpperCase()) {
            case "VIP" -> new DescVIP();
            case "FRECUENTE" -> new DescClienteFrecuente();
            default -> new DescRegular();
        };
    }

    public static LiquidacionResultado calcularLiquidacion(Huesped huesped, Habitacion habitacion,
                                                          LocalDate fechaIngreso, LocalDate fechaSalida,
                                                          double subtotalConsumos, IDescuentoHotel estrategiaExtra) {
        long diasEstadia = ChronoUnit.DAYS.between(fechaIngreso, fechaSalida);
        double subtotalHospedaje = calcularSubtotalHospedaje(habitacion, fechaIngreso, fechaSalida);
        double subtotal = redondear(subtotalHospedaje + subtotalConsumos);

        IDescuentoHotel estrategia = estrategiaExtra != null ? estrategiaExtra : resolverDescuento(huesped);
        double descuento = redondear(estrategia.calcularDescuento(subtotal));
        double baseImponible = redondear(subtotal - descuento);

        boolean exonerado = huesped != null && huesped.esExtranjeroNoDomiciliado() && diasEstadia < 60;
        double igv = exonerado ? 0.0 : redondear(baseImponible * 0.18);
        double total = redondear(baseImponible + igv);

        return new LiquidacionResultado(
                subtotalHospedaje,
                redondear(subtotalConsumos),
                subtotal,
                descuento,
                baseImponible,
                igv,
                exonerado,
                total
        );
    }

    private static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}