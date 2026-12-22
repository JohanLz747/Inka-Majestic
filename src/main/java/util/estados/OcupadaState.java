/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util.estados;

import modelo.entidades.Habitacion;

public class OcupadaState implements EstadoHabitacion {
    @Override
    public String getNombre() { return "OCUPADA"; }

    @Override
    public boolean permiteReserva() { return false; }

    @Override
    public void cambiarEstado(Habitacion habitacion, EstadoHabitacion nuevoEstado) {
        if (nuevoEstado instanceof EnLimpiezaState) {
            habitacion.setEstado(nuevoEstado);
        } else {
            throw new IllegalStateException("Una habitación OCUPADA solo puede pasar a EN_LIMPIEZA");
        }
    }
}
