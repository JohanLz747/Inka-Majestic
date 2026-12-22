/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import modelo.dao.MemoriaDataStore;
import modelo.entidades.Administrador;
import modelo.entidades.Habitacion;
import modelo.entidades.Huesped;
import modelo.entidades.Persona;
import modelo.entidades.Personal;
import modelo.entidades.Recepcionista;
import util.HabitacionFactory;
import util.estados.DisponibleState;
import util.estados.EstadoHabitacion;
import util.excepciones.CredencialesInvalidasException;

public class ControladorHoteleria {
    private final MemoriaDataStore store = MemoriaDataStore.getInstancia();
    private final Map<String, Double> tarifasPorTipo = new HashMap<>();
    private double recargoTemporadaAltaPorcentaje = 25.0; // Regla: 25% de junio a septiembre

    public ControladorHoteleria() {
        tarifasPorTipo.put("SIMPLE", 180.0);
        tarifasPorTipo.put("MATRIMONIAL", 260.0);
        tarifasPorTipo.put("SUITE EJECUTIVA", 420.0);
    }

    public Persona autenticar(String correo, String claveOCodigo) throws CredencialesInvalidasException {
        if (correo == null || correo.isBlank() || claveOCodigo == null || claveOCodigo.isBlank()) {
            throw new CredencialesInvalidasException("Debe ingresar correo y contraseña/documento.");
        }
        String correoLimpio = correo.trim().toLowerCase();
        String valorLimpio = claveOCodigo.trim();

        for (Personal p : store.personal) {
            if (p.getCorreo().toLowerCase().equals(correoLimpio) && p.getContrasena().equals(valorLimpio)) {
                return p;
            }
        }
        for (Huesped h : store.huespedes) {
            if (h.getCorreo().toLowerCase().equals(correoLimpio)
                    && (h.getDocumento().equalsIgnoreCase(valorLimpio) || h.getCodigo().equalsIgnoreCase(valorLimpio))) {
                return h;
            }
        }
        throw new CredencialesInvalidasException("Correo o credenciales inválidas.");
    }

    // --- HUÉSPEDES ---
    public boolean registrarHuesped(Huesped huesped) {
        if (huesped == null || huesped.getDocumento() == null || huesped.getDocumento().isBlank()) {
            return false;
        }
        boolean existe = store.huespedes.stream()
                .anyMatch(h -> h.getDocumento().equalsIgnoreCase(huesped.getDocumento().trim()));
        if (existe) {
            return false;
        }
        return store.huespedes.add(huesped);
    }

    public List<Huesped> buscarHuespedes(String filtro) {
        String f = filtro == null ? "" : filtro.trim().toLowerCase();
        return store.huespedes.stream()
                .filter(h -> f.isEmpty()
                        || h.getDocumento().toLowerCase().contains(f)
                        || h.getNombreCompleto().toLowerCase().contains(f))
                .toList();
    }

    public List<Huesped> listarHuespedes() {
        return List.copyOf(store.huespedes);
    }

    // --- PERSONAL ---
    public boolean registrarPersonal(String codigo, String documento, String nombres, String apellidos,
                                   String correo, String contrasena, String rol) {
        if (rol == null) {
            return false;
        }
        Personal nuevo = switch (rol.trim().toUpperCase()) {
            case "ADMINISTRADOR" -> new Administrador(codigo, documento, nombres, apellidos, correo, contrasena);
            case "RECEPCIONISTA" -> new Recepcionista(codigo, documento, nombres, apellidos, correo, contrasena);
            default -> null;
        };
        if (nuevo == null) {
            return false;
        }
        return store.personal.add(nuevo);
    }

    public List<Personal> listarPersonal() {
        return List.copyOf(store.personal);
    }

    // --- HABITACIONES Y TARIFAS ---
    public Habitacion registrarHabitacion(String tipo, String numero, String sede, int piso, double precioBase) {
        double precio = precioBase > 0 ? precioBase : tarifasPorTipo.getOrDefault(tipo.toUpperCase(), 150.0);
        Habitacion hab = HabitacionFactory.crearHabitacion(tipo, numero, sede, piso, precio, new DisponibleState());
        store.habitaciones.add(hab);
        return hab;
    }

    public boolean actualizarHabitacion(String numeroOriginal, String nuevoTipo, String sede, int piso,
                                        double precioBase, EstadoHabitacion nuevoEstado) {
        for (int i = 0; i < store.habitaciones.size(); i++) {
            Habitacion actual = store.habitaciones.get(i);
            if (actual.getNumero().equalsIgnoreCase(numeroOriginal)) {
                Habitacion reemplazo = HabitacionFactory.crearHabitacion(
                        nuevoTipo, actual.getNumero(), sede, piso, precioBase,
                        nuevoEstado != null ? nuevoEstado : actual.getEstado());
                store.habitaciones.set(i, reemplazo);
                return true;
            }
        }
        return false;
    }

    public boolean darBajaHabitacion(String numero) {
        return store.habitaciones.removeIf(h -> h.getNumero().equalsIgnoreCase(numero));
    }

    public void cambiarEstadoHabitacion(Habitacion habitacion, EstadoHabitacion nuevoEstado) {
        habitacion.getEstado().cambiarEstado(habitacion, nuevoEstado);
    }

    public void actualizarTarifaBase(String tipo, double nuevoPrecio) {
        if (tipo != null && nuevoPrecio > 0) {
            tarifasPorTipo.put(tipo.trim().toUpperCase(), nuevoPrecio);
        }
    }

    public double getTarifaBase(String tipo) {
        return tarifasPorTipo.getOrDefault(tipo == null ? "" : tipo.trim().toUpperCase(), 0.0);
    }

    public void setRecargoTemporadaAltaPorcentaje(double porcentaje) {
        this.recargoTemporadaAltaPorcentaje = porcentaje;
    }

    public double getRecargoTemporadaAltaPorcentaje() {
        return recargoTemporadaAltaPorcentaje;
    }

    public List<Habitacion> listarHabitaciones() {
        return List.copyOf(store.habitaciones);
    }
}