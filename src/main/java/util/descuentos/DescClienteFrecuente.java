/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util.descuentos;

public class DescClienteFrecuente implements IDescuentoHotel {
    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal * 0.05;
    }
}