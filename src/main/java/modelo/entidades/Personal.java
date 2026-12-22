/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

public abstract class Personal extends Persona {
    private String contrasena;
    private String rol; // ADMINISTRADOR, RECEPCIONISTA

    public Personal() {
    }

    public Personal(String codigo, String documento, String nombres, String apellidos,
                    String correo, String contrasena, String rol) {
        super(codigo, documento, nombres, apellidos, correo);
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}