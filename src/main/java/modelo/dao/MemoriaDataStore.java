package modelo.dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Administrador;
import modelo.entidades.ComprobantePago;
import modelo.entidades.Consumo;
import modelo.entidades.Habitacion;
import modelo.entidades.Huesped;
import modelo.entidades.Personal;
import modelo.entidades.Recepcionista;
import modelo.entidades.Reserva;
import modelo.entidades.TarifaTemporada;
import util.HabitacionFactory;
import util.estados.DisponibleState;
import util.estados.OcupadaState;

public class MemoriaDataStore {
    private static MemoriaDataStore instancia;

    public final List<Habitacion> habitaciones = new ArrayList<>();
    public final List<Huesped> huespedes = new ArrayList<>();
    public final List<Personal> personal = new ArrayList<>();
    public final List<Reserva> reservas = new ArrayList<>();
    public final List<Consumo> consumos = new ArrayList<>();
    public final List<ComprobantePago> comprobantes = new ArrayList<>();
    public final List<TarifaTemporada> temporadas = new ArrayList<>();

    private MemoriaDataStore() {
        cargarDatosIniciales();
    }

    public static MemoriaDataStore getInstancia() {
        if (instancia == null) {
            instancia = new MemoriaDataStore();
        }
        return instancia;
    }

    private void cargarDatosIniciales() {
        personal.add(new Administrador("ADM-01", "10203040", "Carlos", "Quispe", "admin@inkamajestic.pe", "1234"));
        personal.add(new Recepcionista("REC-01", "40506070", "Lucía", "Mamani", "recepcion@inkamajestic.pe", "1234"));

        Huesped h1 = new Huesped("HUE-01", "70809010", "Mateo", "Flores", "mateo@correo.com",
                "958111222", "PERU", true, "VIP");
        Huesped h2 = new Huesped("HUE-02", "P1234567", "Sarah", "Jenkins", "sarah@mail.com",
                "+15550199", "USA", false, "REGULAR");
        huespedes.add(h1);
        huespedes.add(h2);

        Habitacion hab101 = HabitacionFactory.crearHabitacion("SIMPLE", "101", "AREQUIPA", 1, 180.0, new DisponibleState());
        Habitacion hab201 = HabitacionFactory.crearHabitacion("MATRIMONIAL", "201", "AREQUIPA", 2, 260.0, new OcupadaState());
        Habitacion hab301 = HabitacionFactory.crearHabitacion("SUITE EJECUTIVA", "301", "COLCA", 3, 420.0, new DisponibleState());
        habitaciones.add(hab101);
        habitaciones.add(hab201);
        habitaciones.add(hab301);

        temporadas.add(new TarifaTemporada("TEMP-01", "Temporada Alta Andina", 6, 9, 25.0));

        // Reserva de prueba activa para probar Check-Out y consumos directamente
        Reserva resPrueba = new Reserva("RES-001", h2, hab201, "Lucía Mamani",
                LocalDate.now().minusDays(2), LocalDate.now().minusDays(2), LocalDate.now().plusDays(1), "EN_ESTADIA");
        reservas.add(resPrueba);

        consumos.add(new Consumo("CON-001", "RES-001", "RESTAURANTE", "Cena Andina Alpaca Grill", 2, 75.0, LocalDate.now()));
        consumos.add(new Consumo("CON-002", "RES-001", "TOURS", "Tour Valle del Colca Full Day", 1, 120.0, LocalDate.now()));
    }
}