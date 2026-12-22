/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.time.LocalDate;
import java.util.List;
import modelo.dao.MemoriaDataStore;
import modelo.entidades.Habitacion;
import modelo.entidades.Huesped;
import modelo.entidades.Reserva;
import util.CalculadoraLiquidacion;
import util.estados.OcupadaState;
import util.excepciones.HabitacionNoDisponibleException;
import util.excepciones.ReservaSolapadaException;

public class ControladorReservas {
    private final MemoriaDataStore store = MemoriaDataStore.getInstancia();

    public List<Habitacion> buscarHabitacionesDisponibles(String sede, String tipo,
                                                         LocalDate fechaIngreso, LocalDate fechaSalida) {
        return store.habitaciones.stream()
                .filter(h -> sede == null || sede.isBlank() || sede.equalsIgnoreCase("TODAS")
                        || h.getSede().equalsIgnoreCase(sede))
                .filter(h -> tipo == null || tipo.isBlank() || tipo.equalsIgnoreCase("TODOS")
                        || h.getTipo().equalsIgnoreCase(tipo))
                .filter(Habitacion::puedeReservarse)
                .filter(h -> fechaIngreso == null || fechaSalida == null
                        || !hayCruceFechas(h.getNumero(), fechaIngreso, fechaSalida))
                .toList();
    }

    public boolean hayCruceFechas(String numeroHabitacion, LocalDate ingreso, LocalDate salida) {
        if (ingreso == null || salida == null || !salida.isAfter(ingreso)) {
            throw new IllegalArgumentException("El rango de fechas no es válido.");
        }
        for (Reserva r : store.reservas) {
            if ("CANCELADA".equalsIgnoreCase(r.getEstado()) || "FINALIZADA".equalsIgnoreCase(r.getEstado())) {
                continue;
            }
            if (r.getHabitacion().getNumero().equalsIgnoreCase(numeroHabitacion)) {
                boolean solapa = ingreso.isBefore(r.getFechaSalida()) && salida.isAfter(r.getFechaIngreso());
                if (solapa) {
                    return true;
                }
            }
        }
        return false;
    }

    public double calcularSubtotalEstadia(Habitacion habitacion, LocalDate ingreso, LocalDate salida) {
        return CalculadoraLiquidacion.calcularSubtotalHospedaje(habitacion, ingreso, salida);
    }

    public Reserva registrarReserva(String numeroReserva, Huesped huesped, Habitacion habitacion,
                                    String recepcionista, LocalDate ingreso, LocalDate salida)
            throws HabitacionNoDisponibleException, ReservaSolapadaException {
        if (huesped == null || habitacion == null) {
            throw new IllegalArgumentException("Debe seleccionar un huésped y una habitación.");
        }
        if (!habitacion.puedeReservarse()) {
            throw new HabitacionNoDisponibleException(
                    "La habitación " + habitacion.getNumero() + " no se puede reservar en estado "
                            + habitacion.getNombreEstado() + ".");
        }
        if (hayCruceFechas(habitacion.getNumero(), ingreso, salida)) {
            throw new ReservaSolapadaException(
                    "Ya existe una reserva activa para la habitación " + habitacion.getNumero()
                            + " en las fechas indicadas.");
        }
        Reserva reserva = new Reserva(
                numeroReserva, huesped, habitacion, recepcionista,
                LocalDate.now(), ingreso, salida, "RESERVADA"
        );
        store.reservas.add(reserva);
        return reserva;
    }

    public void realizarCheckIn(Reserva reserva) throws HabitacionNoDisponibleException {
        if (reserva == null) {
            throw new IllegalArgumentException("Seleccione una reserva válida.");
        }
        Habitacion hab = reserva.getHabitacion();
        if ("OCUPADA".equalsIgnoreCase(hab.getNombreEstado()) || "MANTENIMIENTO".equalsIgnoreCase(hab.getNombreEstado())) {
            throw new HabitacionNoDisponibleException("No se puede realizar Check-In en estado " + hab.getNombreEstado());
        }
        reserva.setEstado("EN_ESTADIA");
        hab.getEstado().cambiarEstado(hab, new OcupadaState());
    }

    public List<Reserva> listarReservas() {
        return List.copyOf(store.reservas);
    }

    public List<Reserva> listarReservasActivas() {
        return store.reservas.stream()
                .filter(r -> "RESERVADA".equalsIgnoreCase(r.getEstado()) || "EN_ESTADIA".equalsIgnoreCase(r.getEstado()))
                .toList();
    }
}