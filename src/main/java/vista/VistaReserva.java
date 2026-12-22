/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import controlador.ControladorHoteleria;
import controlador.ControladorReservas;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.*;
import util.excepciones.HabitacionNoDisponibleException;
import util.excepciones.ReservaSolapadaException;

public class VistaReserva extends javax.swing.JFrame {

    private final ControladorHoteleria ctrlHotel = new ControladorHoteleria();
    private final ControladorReservas ctrlRes = new ControladorReservas();
    private Persona usuarioActual;

    private JComboBox<Huesped> cboHuesped;
    private JComboBox<String> cboSede, cboTipo;
    private JTextField txtIngreso, txtSalida;
    private JLabel lblCostoEstimado;
    private DefaultTableModel modHab, modRes;
    private JTable tblHab, tblRes;
    private List<Habitacion> disponiblesActuales;

    public VistaReserva() {
        initComponents();
    }

    public VistaReserva(Persona usuarioActual) {
        this.usuarioActual = usuarioActual;
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Registro de Reservas y Check-In");
        setSize(880, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JPanel pnlSuperior = new JPanel(new GridLayout(4, 4, 8, 8));
        pnlSuperior.setBorder(BorderFactory.createTitledBorder("Nueva Reserva"));

        cboHuesped = new JComboBox<>();
        if (usuarioActual instanceof Huesped h) {
            cboHuesped.addItem(h);
            cboHuesped.setEnabled(false);
        } else {
            ctrlHotel.listarHuespedes().forEach(cboHuesped::addItem);
        }

        cboSede = new JComboBox<>(new String[]{"TODAS", "AREQUIPA", "COLCA"});
        cboTipo = new JComboBox<>(new String[]{"TODOS", "SIMPLE", "MATRIMONIAL", "SUITE EJECUTIVA"});
        txtIngreso = new JTextField(LocalDate.now().toString());
        txtSalida = new JTextField(LocalDate.now().plusDays(2).toString());
        lblCostoEstimado = new JLabel("S/ 0.00");

        JButton btnBuscarDisp = new JButton("Buscar Disponibles");
        JButton btnReservar = new JButton("RESERVAR");
        JButton btnCheckIn = new JButton("CHECK-IN (Reserva seleccionada)");
        btnCheckIn.setEnabled(!(usuarioActual instanceof Huesped));

        pnlSuperior.add(new JLabel("Huésped:"));
        pnlSuperior.add(cboHuesped);
        pnlSuperior.add(new JLabel("Sede:"));
        pnlSuperior.add(cboSede);
        pnlSuperior.add(new JLabel("Tipo Hab.:"));
        pnlSuperior.add(cboTipo);
        pnlSuperior.add(new JLabel("Ingreso (AAAA-MM-DD):"));
        pnlSuperior.add(txtIngreso);
        pnlSuperior.add(new JLabel("Salida (AAAA-MM-DD):"));
        pnlSuperior.add(txtSalida);
        pnlSuperior.add(new JLabel("Hospedaje estimado:"));
        pnlSuperior.add(lblCostoEstimado);
        pnlSuperior.add(btnBuscarDisp);
        pnlSuperior.add(btnReservar);
        pnlSuperior.add(new JLabel());
        pnlSuperior.add(btnCheckIn);

        modHab = new DefaultTableModel(new String[]{"Número", "Sede", "Piso", "Tipo", "Precio Base", "Estado"}, 0);
        tblHab = new JTable(modHab);

        modRes = new DefaultTableModel(new String[]{"N° Reserva", "Huésped", "Habitación", "Ingreso", "Salida", "Estado"}, 0);
        tblRes = new JTable(modRes);

        btnBuscarDisp.addActionListener(e -> buscarDisponibles());

        tblHab.getSelectionModel().addListSelectionListener(e -> {
            int fila = tblHab.getSelectedRow();
            if (fila >= 0 && disponiblesActuales != null && fila < disponiblesActuales.size()) {
                try {
                    Habitacion hab = disponiblesActuales.get(fila);
                    double est = ctrlRes.calcularSubtotalEstadia(hab,
                            LocalDate.parse(txtIngreso.getText().trim()),
                            LocalDate.parse(txtSalida.getText().trim()));
                    lblCostoEstimado.setText("S/ " + String.format("%.2f", est));
                } catch (Exception ignored) {
                }
            }
        });

        btnReservar.addActionListener(e -> {
            int fila = tblHab.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione una habitación disponible de la tabla superior.");
                return;
            }
            try {
                Huesped huesped = (Huesped) cboHuesped.getSelectedItem();
                Habitacion hab = disponiblesActuales.get(fila);
                String numRes = "RES-00" + (ctrlRes.listarReservas().size() + 1);
                String responsable = usuarioActual != null ? usuarioActual.getNombreCompleto() : "Sistema";
                ctrlRes.registrarReserva(
                        numRes, huesped, hab, responsable,
                        LocalDate.parse(txtIngreso.getText().trim()),
                        LocalDate.parse(txtSalida.getText().trim())
                );
                JOptionPane.showMessageDialog(this, "Reserva " + numRes + " confirmada.");
                cargarReservas();
                buscarDisponibles();
            } catch (HabitacionNoDisponibleException | ReservaSolapadaException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Regla de Negocio", JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en datos/fechas: " + ex.getMessage());
            }
        });

        btnCheckIn.addActionListener(e -> {
            int fila = tblRes.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione una reserva de la tabla inferior.");
                return;
            }
            try {
                Reserva res = ctrlRes.listarReservas().get(fila);
                ctrlRes.realizarCheckIn(res);
                JOptionPane.showMessageDialog(this, "Check-In realizado. Habitación " + res.getHabitacion().getNumero() + " ahora está OCUPADA.");
                cargarReservas();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(tblHab), new JScrollPane(tblRes));
        split.setDividerLocation(170);

        getContentPane().add(pnlSuperior, BorderLayout.NORTH);
        getContentPane().add(split, BorderLayout.CENTER);
        cargarReservas();
        buscarDisponibles();
        revalidate();
    }

    private void buscarDisponibles() {
        try {
            disponiblesActuales = ctrlRes.buscarHabitacionesDisponibles(
                    cboSede.getSelectedItem().toString(),
                    cboTipo.getSelectedItem().toString(),
                    LocalDate.parse(txtIngreso.getText().trim()),
                    LocalDate.parse(txtSalida.getText().trim())
            );
            modHab.setRowCount(0);
            for (Habitacion h : disponiblesActuales) {
                modHab.addRow(new Object[]{h.getNumero(), h.getSede(), h.getPiso(), h.getTipo(), h.getPrecioBase(), h.getNombreEstado()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Revise el formato de fecha (AAAA-MM-DD): " + ex.getMessage());
        }
    }

    private void cargarReservas() {
        modRes.setRowCount(0);
        for (Reserva r : ctrlRes.listarReservas()) {
            modRes.addRow(new Object[]{
                r.getNumero(), r.getHuesped().getNombreCompleto(), r.getHabitacion().getNumero(),
                r.getFechaIngreso(), r.getFechaSalida(), r.getEstado()
            });
        }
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
