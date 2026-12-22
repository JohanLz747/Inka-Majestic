/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

public class Administrador extends Personal {
    public Administrador() {
        setRol("ADMINISTRADOR");
    }

    public Administrador(String codigo, String documento, String nombres, String apellidos,
                         String correo, String contrasena) {
        super(codigo, documento, nombres, apellidos, correo, contrasena, "ADMINISTRADOR");
    }

    @Override
    public String obtenerPerfil() {
        return "Administrador";
    }
}