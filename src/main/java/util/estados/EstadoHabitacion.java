/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util.estados;

import modelo.entidades.Habitacion;

public interface EstadoHabitacion {
    String getNombre();
    boolean permiteReserva();
    void cambiarEstado(Habitacion habitacion, EstadoHabitacion nuevoEstado);
}