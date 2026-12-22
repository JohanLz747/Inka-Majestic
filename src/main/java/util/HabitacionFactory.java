/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import modelo.entidades.Habitacion;
import modelo.entidades.HabitacionMatrimonial;
import modelo.entidades.HabitacionSimple;
import modelo.entidades.SuiteEjecutiva;
import util.estados.DisponibleState;
import util.estados.EstadoHabitacion;

public class HabitacionFactory {
    public static Habitacion crearHabitacion(String tipo, String numero, String sede, int piso,
                                             double precioBase, EstadoHabitacion estadoInicial) {
        EstadoHabitacion estado = estadoInicial != null ? estadoInicial : new DisponibleState();
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de habitación no puede ser nulo");
        }
        return switch (tipo.trim().toUpperCase()) {
            case "SIMPLE" -> new HabitacionSimple(numero, sede, piso, precioBase, estado);
            case "MATRIMONIAL" -> new HabitacionMatrimonial(numero, sede, piso, precioBase, estado);
            case "SUITE", "SUITE EJECUTIVA" -> new SuiteEjecutiva(numero, sede, piso, precioBase, estado);
            default -> throw new IllegalArgumentException("Tipo de habitación no válido: " + tipo);
        };
    }
}