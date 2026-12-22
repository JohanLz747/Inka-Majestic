/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util.estados;

import modelo.entidades.Habitacion;

public class MantenimientoState implements EstadoHabitacion {
    @Override
    public String getNombre() { return "MANTENIMIENTO"; }

    @Override
    public boolean permiteReserva() { return false; }

    @Override
    public void cambiarEstado(Habitacion habitacion, EstadoHabitacion nuevoEstado) {
        if (nuevoEstado instanceof DisponibleState || nuevoEstado instanceof EnLimpiezaState) {
            habitacion.setEstado(nuevoEstado);
        } else {
            throw new IllegalStateException("Transición no permitida desde MANTENIMIENTO a " + nuevoEstado.getNombre());
        }
    }
}