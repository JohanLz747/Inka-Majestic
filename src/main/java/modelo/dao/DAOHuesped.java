    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.dao;

import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Huesped;

public class DAOHuesped implements DAO<Huesped, String> {
    private final List<Huesped> datos = MemoriaDataStore.getInstancia().huespedes;

    @Override
    public boolean registrar(Huesped huesped) {
        if (huesped == null || buscarPorId(huesped.getCodigo()) != null) {
            return false;
        }
        return datos.add(huesped);
    }

    @Override
    public boolean actualizar(Huesped huesped) {
        if (huesped == null) {
            return false;
        }
        for (int i = 0; i < datos.size(); i++) {
            if (datos.get(i).getCodigo().equalsIgnoreCase(huesped.getCodigo())) {
                datos.set(i, huesped);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(String codigo) {
        return datos.removeIf(h -> h.getCodigo().equalsIgnoreCase(codigo));
    }

    @Override
    public Huesped buscarPorId(String codigo) {
        for (Huesped h : datos) {
            if (h.getCodigo().equalsIgnoreCase(codigo)) {
                return h;
            }
        }
        return null;
    }

    public Huesped buscarPorDocumento(String documento) {
        for (Huesped h : datos) {
            if (h.getDocumento().equalsIgnoreCase(documento.trim())) {
                return h;
            }
        }
        return null;
    }

    public List<Huesped> buscarPorNombre(String texto) {
        List<Huesped> resultado = new ArrayList<>();
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        for (Huesped h : datos) {
            if (h.getNombreCompleto().toLowerCase().contains(filtro)) {
                resultado.add(h);
            }
        }
        return resultado;
    }

    @Override
    public List<Huesped> listarTodos() {
        return new ArrayList<>(datos);
    }
}