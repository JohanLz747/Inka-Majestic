package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {

    private static final String URL = "jdbc:sqlite:inka_majestic.db";
    private static Connection conexion;

    private ConexionBD() {
    }

    public static Connection getConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(URL);
            inicializarEsquema(conexion);
            sembrarDatosIniciales(conexion);
        }
        return conexion;
    }

    private static void inicializarEsquema(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("""
                CREATE TABLE IF NOT EXISTS personas (
                    codigo TEXT PRIMARY KEY,
                    documento TEXT UNIQUE NOT NULL,
                    nombres TEXT NOT NULL,
                    apellidos TEXT NOT NULL,
                    correo TEXT UNIQUE NOT NULL,
                    telefono TEXT,
                    nacionalidad TEXT,
                    domiciliado INTEGER DEFAULT 1,
                    categoria TEXT,
                    rol TEXT NOT NULL,
                    clave TEXT
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS habitaciones (
                    numero TEXT PRIMARY KEY,
                    sede TEXT NOT NULL,
                    piso INTEGER NOT NULL,
                    tipo TEXT NOT NULL,
                    precio_base REAL NOT NULL,
                    estado TEXT NOT NULL
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS reservas (
                    numero TEXT PRIMARY KEY,
                    codigo_huesped TEXT NOT NULL,
                    numero_habitacion TEXT NOT NULL,
                    responsable TEXT,
                    fecha_ingreso TEXT NOT NULL,
                    fecha_salida TEXT NOT NULL,
                    estado TEXT NOT NULL,
                    FOREIGN KEY (codigo_huesped) REFERENCES personas(codigo),
                    FOREIGN KEY (numero_habitacion) REFERENCES habitaciones(numero)
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS consumos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    numero_reserva TEXT NOT NULL,
                    tipo_servicio TEXT NOT NULL,
                    descripcion TEXT NOT NULL,
                    cantidad INTEGER NOT NULL,
                    precio_unitario REAL NOT NULL,
                    fecha TEXT NOT NULL,
                    FOREIGN KEY (numero_reserva) REFERENCES reservas(numero)
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS comprobantes (
                    numero TEXT PRIMARY KEY,
                    numero_reserva TEXT NOT NULL,
                    fecha TEXT NOT NULL,
                    subtotal_hospedaje REAL NOT NULL,
                    subtotal_consumos REAL NOT NULL,
                    descuento REAL NOT NULL,
                    igv REAL NOT NULL,
                    exonerado INTEGER NOT NULL,
                    total REAL NOT NULL,
                    forma_pago TEXT NOT NULL,
                    FOREIGN KEY (numero_reserva) REFERENCES reservas(numero)
                )
            """);
        }
    }

    private static void sembrarDatosIniciales(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM personas")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    st.execute("""
                        INSERT INTO personas (codigo, documento, nombres, apellidos, correo, telefono, nacionalidad, domiciliado, categoria, rol, clave)
                        VALUES ('USR-01', '12345678', 'Admin', 'Sistema', 'admin@inkamajestic.pe', '999000111', 'Peruana', 1, 'STAFF', 'ADMINISTRADOR', '1234')
                    """);
                    st.execute("""
                        INSERT INTO personas (codigo, documento, nombres, apellidos, correo, telefono, nacionalidad, domiciliado, categoria, rol, clave)
                        VALUES ('HUE-01', '70112233', 'Carlos', 'Quispe', 'carlos.quispe@correo.pe', '987654321', 'Peruana', 1, 'ESTANDAR', 'HUESPED', NULL)
                    """);
                }
            }

            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM habitaciones")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    st.execute("""
                        INSERT INTO habitaciones (numero, sede, piso, tipo, precio_base, estado)
                        VALUES
                            ('101', 'Arequipa', 1, 'SIMPLE', 120.0, 'DISPONIBLE'),
                            ('102', 'Arequipa', 1, 'DOBLE', 180.0, 'DISPONIBLE'),
                            ('201', 'Arequipa', 2, 'SUITE', 320.0, 'DISPONIBLE')
                    """);
                }
            }
        }
    }
}