/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

import java.time.LocalDate;

public class ComprobantePago {
    private String numero;
    private Reserva reserva;
    private LocalDate fecha;
    private double subtotalHospedaje;
    private double subtotalConsumos;
    private double descuento;
    private double igv;
    private boolean exonerado;
    private double total;
    private String formaPago; // EFECTIVO, TARJETA, TRANSFERENCIA

    public ComprobantePago() {
    }

    public ComprobantePago(String numero, Reserva reserva, LocalDate fecha,
                           double subtotalHospedaje, double subtotalConsumos,
                           double descuento, double igv, boolean exonerado,
                           double total, String formaPago) {
        this.numero = numero;
        this.reserva = reserva;
        this.fecha = fecha;
        this.subtotalHospedaje = subtotalHospedaje;
        this.subtotalConsumos = subtotalConsumos;
        this.descuento = descuento;
        this.igv = igv;
        this.exonerado = exonerado;
        this.total = total;
        this.formaPago = formaPago;
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public Reserva getReserva() { return reserva; }
    public void setReserva(Reserva reserva) { this.reserva = reserva; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public double getSubtotalHospedaje() { return subtotalHospedaje; }
    public void setSubtotalHospedaje(double subtotalHospedaje) { this.subtotalHospedaje = subtotalHospedaje; }

    public double getSubtotalConsumos() { return subtotalConsumos; }
    public void setSubtotalConsumos(double subtotalConsumos) { this.subtotalConsumos = subtotalConsumos; }

    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }

    public double getIgv() { return igv; }
    public void setIgv(double igv) { this.igv = igv; }

    public boolean isExonerado() { return exonerado; }
    public void setExonerado(boolean exonerado) { this.exonerado = exonerado; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getFormaPago() { return formaPago; }
    public void setFormaPago(String formaPago) { this.formaPago = formaPago; }
}