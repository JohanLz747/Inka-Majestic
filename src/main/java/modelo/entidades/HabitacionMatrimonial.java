/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

import util.estados.EstadoHabitacion;

public class HabitacionMatrimonial extends Habitacion {
    public HabitacionMatrimonial(String numero, String sede, int piso, double precioBase, EstadoHabitacion estado) {
        super(numero, sede, piso, "MATRIMONIAL", precioBase, estado);
    }

    @Override
    public double calcularCostoNoche(boolean esTemporadaAlta) {
        return esTemporadaAlta ? getPrecioBase() * 1.25 : getPrecioBase();
    }
}