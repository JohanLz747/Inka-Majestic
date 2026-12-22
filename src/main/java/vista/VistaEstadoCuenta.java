/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import controlador.ControladorConsumos;
import controlador.ControladorHoteleria;
import controlador.ControladorReservas;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Consumo;
import modelo.entidades.Habitacion;
import modelo.entidades.Huesped;
import modelo.entidades.Persona;
import modelo.entidades.Reserva;

public class VistaEstadoCuenta extends javax.swing.JFrame {

    private final ControladorHoteleria ctrlHotel = new ControladorHoteleria();
    private final ControladorReservas ctrlRes = new ControladorReservas();
    private final ControladorConsumos ctrlCon = new ControladorConsumos();
    private Persona usuarioActual;

    public VistaEstadoCuenta() {
        initComponents();
    }

    public VistaEstadoCuenta(Persona usuarioActual) {
        this.usuarioActual = usuarioActual;
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Consulta de Disponibilidad y Estado de Cuenta");
        setSize(800, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        DefaultTableModel modHab = new DefaultTableModel(new String[]{"Número", "Sede", "Piso", "Tipo", "Precio Base", "Estado"}, 0);
        for (Habitacion h : ctrlHotel.listarHabitaciones()) {
            modHab.addRow(new Object[]{h.getNumero(), h.getSede(), h.getPiso(), h.getTipo(), h.getPrecioBase(), h.getNombreEstado()});
        }
        tabs.addTab("Disponibilidad de Habitaciones", new JScrollPane(new JTable(modHab)));

        DefaultTableModel modCuenta = new DefaultTableModel(new String[]{"Reserva", "Huésped", "Habitación", "Estado Reserva", "Total Consumos (S/)"}, 0);
        for (Reserva r : ctrlRes.listarReservas()) {
            if (usuarioActual instanceof Huesped h && !r.getHuesped().getCodigo().equalsIgnoreCase(h.getCodigo())) {
                continue;
            }
            double totalCons = ctrlCon.calcularTotalConsumos(r.getNumero());
            modCuenta.addRow(new Object[]{
                r.getNumero(), r.getHuesped().getNombreCompleto(),
                r.getHabitacion().getNumero(), r.getEstado(), String.format("%.2f", totalCons)
            });
        }
        tabs.addTab("Reservas y Consumos Acumulados", new JScrollPane(new JTable(modCuenta)));

        DefaultTableModel modDetalle = new DefaultTableModel(new String[]{"Reserva", "Servicio", "Descripción", "Cant.", "Subtotal (S/)"}, 0);
        for (Reserva r : ctrlRes.listarReservas()) {
            if (usuarioActual instanceof Huesped h && !r.getHuesped().getCodigo().equalsIgnoreCase(h.getCodigo())) {
                continue;
            }
            for (Consumo c : ctrlCon.obtenerConsumosReserva(r.getNumero())) {
                modDetalle.addRow(new Object[]{c.getNumeroReserva(), c.getTipoServicio(), c.getDescripcion(), c.getCantidad(), c.getSubtotal()});
            }
        }
        tabs.addTab("Detalle de Consumos", new JScrollPane(new JTable(modDetalle)));

        getContentPane().add(tabs, BorderLayout.CENTER);
        revalidate();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
