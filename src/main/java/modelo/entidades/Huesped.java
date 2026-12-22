/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

public class Huesped extends Persona {
    private String telefono;
    private String nacionalidad;
    private boolean domiciliado;
    private String categoria; // REGULAR, FRECUENTE, VIP

    public Huesped() {
    }

    public Huesped(String codigo, String documento, String nombres, String apellidos,
                   String correo, String telefono, String nacionalidad,
                   boolean domiciliado, String categoria) {
        super(codigo, documento, nombres, apellidos, correo);
        this.telefono = telefono;
        this.nacionalidad = nacionalidad;
        this.domiciliado = domiciliado;
        this.categoria = categoria;
    }

    @Override
    public String obtenerPerfil() {
        return "Huésped (" + categoria + ")";
    }

    public boolean esExtranjeroNoDomiciliado() {
        return !"PERU".equalsIgnoreCase(nacionalidad.trim())
                && !"PERÚ".equalsIgnoreCase(nacionalidad.trim())
                && !domiciliado;
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public boolean isDomiciliado() { return domiciliado; }
    public void setDomiciliado(boolean domiciliado) { this.domiciliado = domiciliado; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}