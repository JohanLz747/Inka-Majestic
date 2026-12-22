/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import modelo.dao.MemoriaDataStore;
import modelo.entidades.Consumo;
import modelo.entidades.Habitacion;
import modelo.entidades.Huesped;
import modelo.entidades.Reserva;
import util.CalculadoraLiquidacion;

public class ControladorReportes {
    private final MemoriaDataStore store = MemoriaDataStore.getInstancia();

    public record FilaOcupacion(String sede, String tipoHabitacion, long totalHabitaciones,
                                long ocupadas, double porcentajeOcupacion) {}

    public List<FilaOcupacion> obtenerOcupacionPorSedeYTipo() {
        Map<String, List<Habitacion>> agrupado = store.habitaciones.stream()
                .collect(Collectors.groupingBy(h -> h.getSede() + "|" + h.getTipo()));

        return agrupado.entrySet().stream()
                .map(entry -> {
                    String[] partes = entry.getKey().split("\\|");
                    String sede = partes[0];
                    String tipo = partes.length > 1 ? partes[1] : "";
                    List<Habitacion> lista = entry.getValue();
                    long total = lista.size();
                    long ocupadas = lista.stream()
                            .filter(h -> "OCUPADA".equalsIgnoreCase(h.getNombreEstado()))
                            .count();
                    double porcentaje = total == 0 ? 0.0 : Math.round(((ocupadas * 100.0) / total) * 100.0) / 100.0;
                    return new FilaOcupacion(sede, tipo, total, ocupadas, porcentaje);
                })
                .toList();
    }

    public Map<String, Double> obtenerFacturacionDiariaDiscriminada(LocalDate fecha) {
        double alojamiento = store.reservas.stream()
                .filter(r -> !"CANCELADA".equalsIgnoreCase(r.getEstado()))
                .filter(r -> fecha == null || fecha.equals(r.getFechaIngreso()))
                .mapToDouble(r -> CalculadoraLiquidacion.calcularSubtotalHospedaje(
                        r.getHabitacion(), r.getFechaIngreso(), r.getFechaSalida()))
                .sum();

        Map<String, Double> porServicio = store.consumos.stream()
                .filter(c -> fecha == null || fecha.equals(c.getFecha()))
                .collect(Collectors.groupingBy(
                        c -> c.getTipoServicio().toUpperCase(),
                        Collectors.summingDouble(Consumo::getSubtotal)
                ));

        return Map.of(
                "ALOJAMIENTO", redondear(alojamiento),
                "RESTAURANTE", redondear(porServicio.getOrDefault("RESTAURANTE", 0.0)),
                "SPA", redondear(porServicio.getOrDefault("SPA", 0.0)),
                "TOURS", redondear(porServicio.getOrDefault("TOURS", 0.0))
        );
    }

    public List<Huesped> obtenerExtranjerosExoneradosSunat() {
        return store.reservas.stream()
                .filter(r -> r.getHuesped() != null && r.getHuesped().esExtranjeroNoDomiciliado())
                .map(Reserva::getHuesped)
                .distinct()
                .toList();
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}