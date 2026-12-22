/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util.estados;

import modelo.entidades.Habitacion;

public class DisponibleState implements EstadoHabitacion {
    @Override
    public String getNombre() { return "DISPONIBLE"; }

    @Override
    public boolean permiteReserva() { return true; }

    @Override
    public void cambiarEstado(Habitacion habitacion, EstadoHabitacion nuevoEstado) {
        if (nuevoEstado instanceof OcupadaState || nuevoEstado instanceof MantenimientoState) {
            habitacion.setEstado(nuevoEstado);
        } else {
            throw new IllegalStateException("Transición no permitida desde DISPONIBLE a " + nuevoEstado.getNombre());
        }
    }
}