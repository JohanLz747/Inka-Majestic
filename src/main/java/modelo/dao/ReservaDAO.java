package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import modelo.entidades.Habitacion;
import modelo.entidades.Huesped;
import modelo.entidades.Reserva;
import util.ConexionBD;

public class ReservaDAO {

    public void guardar(Reserva r, String responsable) throws SQLException {
        String sql = """
            INSERT OR REPLACE INTO reservas (
                numero, codigo_huesped, numero_habitacion, responsable, fecha_ingreso, fecha_salida, estado
            ) VALUES (?, ?, ?, ?, ?, ?, ?)
        """;
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, r.getNumero());
            ps.setString(2, r.getHuesped().getCodigo());
            ps.setString(3, r.getHabitacion().getNumero());
            ps.setString(4, responsable != null ? responsable : "SISTEMA");
            ps.setString(5, r.getFechaIngreso().toString());
            ps.setString(6, r.getFechaSalida().toString());
            ps.setString(7, r.getEstado());
            ps.executeUpdate();
        }
    }

    public List<Reserva> listarTodas(List<Huesped> huespedes, List<Habitacion> habitaciones) throws SQLException {
        Map<String, Huesped> mapaHuespedes = huespedes.stream()
                .collect(Collectors.toMap(Huesped::getCodigo, Function.identity(), (a, b) -> a));
        Map<String, Habitacion> mapaHabitaciones = habitaciones.stream()
                .collect(Collectors.toMap(Habitacion::getNumero, Function.identity(), (a, b) -> a));

        List<Reserva> lista = new ArrayList<>();
        String sql = """
            SELECT numero, codigo_huesped, numero_habitacion, responsable, fecha_ingreso, fecha_salida, estado
            FROM reservas
        """;
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Huesped h = mapaHuespedes.get(rs.getString("codigo_huesped"));
                Habitacion hab = mapaHabitaciones.get(rs.getString("numero_habitacion"));
                if (h == null || hab == null) {
                    continue;
                }
                LocalDate ingreso = LocalDate.parse(rs.getString("fecha_ingreso"));
                LocalDate salida = LocalDate.parse(rs.getString("fecha_salida"));
                Reserva r = new Reserva(
                        rs.getString("numero"),
                        h,
                        hab,
                        rs.getString("responsable"),
                        ingreso,
                        ingreso,
                        salida,
                        rs.getString("estado")
                );
                lista.add(r);
            }
        }
        return lista;
    }

    public void actualizarEstado(String numeroReserva, String nuevoEstado) throws SQLException {
        String sql = "UPDATE reservas SET estado = ? WHERE numero = ?";
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setString(2, numeroReserva);
            ps.executeUpdate();
        }
    }
}