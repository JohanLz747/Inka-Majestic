/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nocturno
 */
package modelo.dao;

import java.util.List;

public interface DAO<T, ID> {
    boolean registrar(T entidad);
    boolean actualizar(T entidad);
    boolean eliminar(ID id);
    T buscarPorId(ID id);
    List<T> listarTodos();
}