/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

import java.time.LocalDate;

public class Reserva {
    private String numero;
    private Huesped huesped;
    private Habitacion habitacion;
    private String recepcionista;
    private LocalDate fechaReserva;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private String estado; // RESERVADA, EN_ESTADIA, FINALIZADA, CANCELADA

    public Reserva() {
    }

    public Reserva(String numero, Huesped huesped, Habitacion habitacion, String recepcionista,
                   LocalDate fechaReserva, LocalDate fechaIngreso, LocalDate fechaSalida, String estado) {
        this.numero = numero;
        this.huesped = huesped;
        this.habitacion = habitacion;
        this.recepcionista = recepcionista;
        this.fechaReserva = fechaReserva;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.estado = estado;
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public Huesped getHuesped() { return huesped; }
    public void setHuesped(Huesped huesped) { this.huesped = huesped; }

    public Habitacion getHabitacion() { return habitacion; }
    public void setHabitacion(Habitacion habitacion) { this.habitacion = habitacion; }

    public String getRecepcionista() { return recepcionista; }
    public void setRecepcionista(String recepcionista) { this.recepcionista = recepcionista; }

    public LocalDate getFechaReserva() { return fechaReserva; }
    public void setFechaReserva(LocalDate fechaReserva) { this.fechaReserva = fechaReserva; }

    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public LocalDate getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDate fechaSalida) { this.fechaSalida = fechaSalida; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return numero + " - Hab. " + (habitacion != null ? habitacion.getNumero() : "")
                + " (" + (huesped != null ? huesped.getNombreCompleto() : "") + ")";
    }
}