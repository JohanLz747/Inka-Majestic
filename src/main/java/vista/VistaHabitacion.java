package vista;

import controlador.ControladorHoteleria;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Habitacion;
import util.estados.*;

public class VistaHabitacion extends javax.swing.JFrame {

    private final ControladorHoteleria ctrl = new ControladorHoteleria();
    private JTextField txtNumero, txtPiso, txtPrecio;
    private JComboBox<String> cboSede, cboTipo, cboEstado;
    private DefaultTableModel modeloTabla;
    private JTable tabla;

    public VistaHabitacion() {
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Mantenimiento de Habitaciones");
        setSize(760, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JPanel pnlForm = new JPanel(new GridLayout(4, 4, 8, 8));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Datos de Habitación"));

        txtNumero = new JTextField();
        cboSede = new JComboBox<>(new String[]{"AREQUIPA", "COLCA"});
        txtPiso = new JTextField("1");
        cboTipo = new JComboBox<>(new String[]{"SIMPLE", "MATRIMONIAL", "SUITE EJECUTIVA"});
        txtPrecio = new JTextField("180.0");
        cboEstado = new JComboBox<>(new String[]{"DISPONIBLE", "OCUPADA", "EN_LIMPIEZA", "MANTENIMIENTO"});

        JButton btnGuardar = new JButton("Registrar");
        JButton btnModificar = new JButton("Actualizar");
        JButton btnEstado = new JButton("Cambiar Estado");
        JButton btnEliminar = new JButton("Dar de Baja");

        pnlForm.add(new JLabel("Número:"));
        pnlForm.add(txtNumero);
        pnlForm.add(new JLabel("Sede:"));
        pnlForm.add(cboSede);
        pnlForm.add(new JLabel("Piso:"));
        pnlForm.add(txtPiso);
        pnlForm.add(new JLabel("Tipo:"));
        pnlForm.add(cboTipo);
        pnlForm.add(new JLabel("Precio Base (S/):"));
        pnlForm.add(txtPrecio);
        pnlForm.add(new JLabel("Estado:"));
        pnlForm.add(cboEstado);
        pnlForm.add(btnGuardar);
        pnlForm.add(btnModificar);
        pnlForm.add(btnEstado);
        pnlForm.add(btnEliminar);

        modeloTabla = new DefaultTableModel(new String[]{"Número", "Sede", "Piso", "Tipo", "Precio Base", "Estado"}, 0);
        tabla = new JTable(modeloTabla);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                txtNumero.setText(modeloTabla.getValueAt(fila, 0).toString());
                cboSede.setSelectedItem(modeloTabla.getValueAt(fila, 1).toString());
                txtPiso.setText(modeloTabla.getValueAt(fila, 2).toString());
                cboTipo.setSelectedItem(modeloTabla.getValueAt(fila, 3).toString());
                txtPrecio.setText(modeloTabla.getValueAt(fila, 4).toString());
                cboEstado.setSelectedItem(modeloTabla.getValueAt(fila, 5).toString());
            }
        });

        btnGuardar.addActionListener(e -> {
            try {
                ctrl.registrarHabitacion(
                        cboTipo.getSelectedItem().toString(),
                        txtNumero.getText().trim(),
                        cboSede.getSelectedItem().toString(),
                        Integer.parseInt(txtPiso.getText().trim()),
                        Double.parseDouble(txtPrecio.getText().trim())
                );
                cargarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnModificar.addActionListener(e -> {
            try {
                EstadoHabitacion est = crearEstado(cboEstado.getSelectedItem().toString());
                ctrl.actualizarHabitacion(
                        txtNumero.getText().trim(),
                        cboTipo.getSelectedItem().toString(),
                        cboSede.getSelectedItem().toString(),
                        Integer.parseInt(txtPiso.getText().trim()),
                        Double.parseDouble(txtPrecio.getText().trim()),
                        est
                );
                cargarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage());
            }
        });

        btnEstado.addActionListener(e -> {
            String num = txtNumero.getText().trim();
            Habitacion hab = ctrl.listarHabitaciones().stream()
                    .filter(h -> h.getNumero().equalsIgnoreCase(num))
                    .findFirst().orElse(null);
            if (hab != null) {
                try {
                    ctrl.cambiarEstadoHabitacion(hab, crearEstado(cboEstado.getSelectedItem().toString()));
                    cargarTabla();
                } catch (IllegalStateException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Transición Inválida", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        btnEliminar.addActionListener(e -> {
            ctrl.darBajaHabitacion(txtNumero.getText().trim());
            cargarTabla();
        });

        getContentPane().add(pnlForm, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(tabla), BorderLayout.CENTER);
        cargarTabla();
        revalidate();
    }

    private EstadoHabitacion crearEstado(String nombre) {
        return switch (nombre) {
            case "OCUPADA" ->
                new OcupadaState();
            case "EN_LIMPIEZA" ->
                new EnLimpiezaState();
            case "MANTENIMIENTO" ->
                new MantenimientoState();
            default ->
                new DisponibleState();
        };
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Habitacion h : ctrl.listarHabitaciones()) {
            modeloTabla.addRow(new Object[]{
                h.getNumero(), h.getSede(), h.getPiso(), h.getTipo(), h.getPrecioBase(), h.getNombreEstado()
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
