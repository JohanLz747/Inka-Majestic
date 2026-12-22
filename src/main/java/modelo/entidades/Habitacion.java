/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

import util.estados.EstadoHabitacion;

public abstract class Habitacion {
    private String numero;
    private String sede; // AREQUIPA, COLCA
    private int piso;
    private String tipo; // SIMPLE, MATRIMONIAL, SUITE
    private double precioBase;
    private EstadoHabitacion estado;

    public Habitacion() {
    }

    public Habitacion(String numero, String sede, int piso, String tipo,
                      double precioBase, EstadoHabitacion estado) {
        this.numero = numero;
        this.sede = sede;
        this.piso = piso;
        this.tipo = tipo;
        this.precioBase = precioBase;
        this.estado = estado;
    }

    public abstract double calcularCostoNoche(boolean esTemporadaAlta);

    public boolean puedeReservarse() {
        return estado != null && estado.permiteReserva();
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getSede() { return sede; }
    public void setSede(String sede) { this.sede = sede; }

    public int getPiso() { return piso; }
    public void setPiso(int piso) { this.piso = piso; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }

    public EstadoHabitacion getEstado() { return estado; }
    public void setEstado(EstadoHabitacion estado) { this.estado = estado; }

    public String getNombreEstado() {
        return estado != null ? estado.getNombre() : "SIN_ESTADO";
    }
}