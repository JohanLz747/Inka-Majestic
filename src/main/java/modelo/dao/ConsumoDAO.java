package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Consumo;
import util.ConexionBD;

public class ConsumoDAO {

    public void guardar(Consumo c) throws SQLException {
        String sql = """
            INSERT INTO consumos (
                numero_reserva, tipo_servicio, descripcion, cantidad, precio_unitario, fecha
            ) VALUES (?, ?, ?, ?, ?, ?)
        """;
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getNumeroReserva());
            ps.setString(2, c.getTipoServicio());
            ps.setString(3, c.getDescripcion());
            ps.setInt(4, c.getCantidad());
            ps.setDouble(5, c.getPrecioUnitario());
            ps.setString(6, c.getFecha() != null ? c.getFecha().toString() : LocalDate.now().toString());
            ps.executeUpdate();
        }
    }

    public List<Consumo> listarPorReserva(String numeroReserva) throws SQLException {
        List<Consumo> lista = new ArrayList<>();
        String sql = """
            SELECT numero_reserva, tipo_servicio, descripcion, cantidad, precio_unitario, fecha
            FROM consumos
            WHERE numero_reserva = ?
            ORDER BY id ASC
        """;
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, numeroReserva);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Consumo c = new Consumo(
                            "CON-" + System.currentTimeMillis(),
                            rs.getString("numero_reserva"),
                            rs.getString("tipo_servicio"),
                            rs.getString("descripcion"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio_unitario"),
                            LocalDate.parse(rs.getString("fecha"))
                    );
                    lista.add(c);
                }
            }
        }
        return lista;
    }
}
