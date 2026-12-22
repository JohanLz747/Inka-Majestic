package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Habitacion;
import util.HabitacionFactory;
import util.ConexionBD;
import util.estados.DisponibleState;
import util.estados.EnLimpiezaState;
import util.estados.EstadoHabitacion;
import util.estados.MantenimientoState;
import util.estados.OcupadaState;

public class HabitacionDAO {

    public void guardar(Habitacion h) throws SQLException {
        String sql = """
            INSERT OR REPLACE INTO habitaciones (numero, sede, piso, tipo, precio_base, estado)
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, h.getNumero());
            ps.setString(2, h.getSede());
            ps.setInt(3, h.getPiso());
            ps.setString(4, h.getTipo());
            ps.setDouble(5, h.getPrecioBase());
            ps.setString(6, h.getNombreEstado());
            ps.executeUpdate();
        }
    }

    public List<Habitacion> listarTodas() throws SQLException {
        List<Habitacion> lista = new ArrayList<>();
        String sql = "SELECT numero, sede, piso, tipo, precio_base, estado FROM habitaciones";
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EstadoHabitacion estado = mapearEstado(rs.getString("estado"));
                Habitacion h = HabitacionFactory.crearHabitacion(
                        rs.getString("tipo"),
                        rs.getString("numero"),
                        rs.getString("sede"),
                        rs.getInt("piso"),
                        rs.getDouble("precio_base"),
                        estado
                );
                lista.add(h);
            }
        }
        return lista;
    }

    public void actualizarEstado(String numero, String estado) throws SQLException {
        String sql = "UPDATE habitaciones SET estado = ? WHERE numero = ?";
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setString(2, numero);
            ps.executeUpdate();
        }
    }

    private EstadoHabitacion mapearEstado(String nombre) {
        if (nombre == null) {
            return new DisponibleState();
        }
        return switch (nombre.toUpperCase()) {
            case "OCUPADA" -> new OcupadaState();
            case "EN_LIMPIEZA" -> new EnLimpiezaState();
            case "MANTENIMIENTO" -> new MantenimientoState();
            default -> new DisponibleState();
        };
    }
}