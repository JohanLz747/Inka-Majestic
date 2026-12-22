/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.List;
import modelo.dao.MemoriaDataStore;
import modelo.entidades.Consumo;
import modelo.entidades.Reserva;
import util.CalculadoraLiquidacion;
import util.CalculadoraLiquidacion.LiquidacionResultado;
import util.descuentos.IDescuentoHotel;
import util.estados.EnLimpiezaState;

public class ControladorConsumos {
    private final MemoriaDataStore store = MemoriaDataStore.getInstancia();

    public void agregarConsumo(Consumo consumo) {
        if (consumo == null) {
            throw new IllegalArgumentException("El consumo no puede ser nulo.");
        }
        if (consumo.getCantidad() <= 0 || consumo.getPrecioUnitario() < 0) {
            throw new IllegalArgumentException("Cantidad o precio unitario no válido.");
        }
        store.consumos.add(consumo);
    }

    public List<Consumo> obtenerConsumosReserva(String numeroReserva) {
        return store.consumos.stream()
                .filter(c -> c.getNumeroReserva().equalsIgnoreCase(numeroReserva))
                .toList();
    }

    public double calcularTotalConsumos(String numeroReserva) {
        return obtenerConsumosReserva(numeroReserva).stream()
                .mapToDouble(Consumo::getSubtotal)
                .sum();
    }

    public LiquidacionResultado previsualizarLiquidacion(Reserva reserva, IDescuentoHotel estrategiaPersonalizada) {
        double totalConsumos = calcularTotalConsumos(reserva.getNumero());
        return CalculadoraLiquidacion.calcularLiquidacion(
                reserva.getHuesped(),
                reserva.getHabitacion(),
                reserva.getFechaIngreso(),
                reserva.getFechaSalida(),
                totalConsumos,
                estrategiaPersonalizada
        );
    }

    public LiquidacionResultado realizarCheckOut(Reserva reserva, IDescuentoHotel estrategiaPersonalizada) {
        LiquidacionResultado liquidacion = previsualizarLiquidacion(reserva, estrategiaPersonalizada);
        reserva.setEstado("FINALIZADA");
        HabitacionEstadoHelper.pasarAEnLimpieza(reserva);
        return liquidacion;
    }

    private static final class HabitacionEstadoHelper {
        private static void pasarAEnLimpieza(Reserva reserva) {
            if (reserva != null && reserva.getHabitacion() != null && reserva.getHabitacion().getEstado() != null) {
                reserva.getHabitacion().getEstado().cambiarEstado(reserva.getHabitacion(), new EnLimpiezaState());
            }
        }
    }
}