/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util.estados;

import modelo.entidades.Habitacion;

public class EnLimpiezaState implements EstadoHabitacion {
    @Override
    public String getNombre() { return "EN_LIMPIEZA"; }

    @Override
    public boolean permiteReserva() { return false; }

    @Override
    public void cambiarEstado(Habitacion habitacion, EstadoHabitacion nuevoEstado) {
        if (nuevoEstado instanceof DisponibleState || nuevoEstado instanceof MantenimientoState) {
            habitacion.setEstado(nuevoEstado);
        } else {
            throw new IllegalStateException("Transición no permitida desde EN_LIMPIEZA a " + nuevoEstado.getNombre());
        }
    }
}