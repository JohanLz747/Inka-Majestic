/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

public class TarifaTemporada {
    private String codigo;
    private String nombre;
    private int mesInicio;
    private int mesFin;
    private double recargoPorcentaje;

    public TarifaTemporada() {
    }

    public TarifaTemporada(String codigo, String nombre, int mesInicio, int mesFin, double recargoPorcentaje) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.mesInicio = mesInicio;
        this.mesFin = mesFin;
        this.recargoPorcentaje = recargoPorcentaje;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getMesInicio() { return mesInicio; }
    public void setMesInicio(int mesInicio) { this.mesInicio = mesInicio; }

    public int getMesFin() { return mesFin; }
    public void setMesFin(int mesFin) { this.mesFin = mesFin; }

    public double getRecargoPorcentaje() { return recargoPorcentaje; }
    public void setRecargoPorcentaje(double recargoPorcentaje) { this.recargoPorcentaje = recargoPorcentaje; }
}