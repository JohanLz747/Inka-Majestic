package vista;

import controlador.ControladorConsumos;
import controlador.ControladorReservas;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Consumo;
import modelo.entidades.Reserva;
import util.CalculadoraLiquidacion.LiquidacionResultado;
import util.IExportablePDF;
import util.ExportadorComprobantePDF;
import util.ExportadorPDF;

public class VistaCheckOut extends javax.swing.JFrame {

    private final ControladorReservas ctrlRes = new ControladorReservas();
    private final ControladorConsumos ctrlCon = new ControladorConsumos();
    private final IExportablePDF exportador = new ExportadorPDF();
    private JComboBox<Reserva> cboReservas;
    private DefaultTableModel modConsumos;
    private JTextArea txtDetalleCuenta;

    public VistaCheckOut() {
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Registro de Consumos y Check-Out");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JPanel pnlTop = new JPanel(new GridLayout(3, 4, 8, 8));
        pnlTop.setBorder(BorderFactory.createTitledBorder("Estadía Activa y Agregar Consumo"));

        cboReservas = new JComboBox<>();
        ctrlRes.listarReservasActivas().forEach(cboReservas::addItem);

        JComboBox<String> cboServicio = new JComboBox<>(new String[]{"RESTAURANTE", "SPA", "TOURS"});
        JTextField txtDesc = new JTextField("Almuerzo Andino");
        JTextField txtCant = new JTextField("1");
        JTextField txtPrecio = new JTextField("65.0");

        JButton btnAgregarConsumo = new JButton("Agregar Consumo");
        JButton btnPrevisualizar = new JButton("Calcular Cuenta");
        JButton btnCheckOut = new JButton("PROCESAR CHECK-OUT");
        JButton btnPdf = new JButton("Exportar Comprobante PDF");

        pnlTop.add(new JLabel("Reserva Activa:"));
        pnlTop.add(cboReservas);
        pnlTop.add(new JLabel("Servicio:"));
        pnlTop.add(cboServicio);
        pnlTop.add(new JLabel("Descripción:"));
        pnlTop.add(txtDesc);
        pnlTop.add(new JLabel("Cant. / Precio Unit.:"));
        JPanel pnlCantPrecio = new JPanel(new GridLayout(1, 2, 4, 4));
        pnlCantPrecio.add(txtCant);
        pnlCantPrecio.add(txtPrecio);
        pnlTop.add(pnlCantPrecio);

        pnlTop.add(btnAgregarConsumo);
        pnlTop.add(btnPrevisualizar);
        pnlTop.add(btnCheckOut);
        pnlTop.add(btnPdf);

        modConsumos = new DefaultTableModel(new String[]{"Servicio", "Descripción", "Cant.", "P. Unit.", "Subtotal", "Fecha"}, 0);
        JTable tblConsumos = new JTable(modConsumos);

        txtDetalleCuenta = new JTextArea(12, 30);
        txtDetalleCuenta.setEditable(false);

        cboReservas.addActionListener(e -> refrescarVista());

        btnAgregarConsumo.addActionListener(e -> {
            Reserva res = (Reserva) cboReservas.getSelectedItem();
            if (res == null) {
                return;
            }
            try {
                Consumo c = new Consumo(
                        "CON-" + System.currentTimeMillis() % 10000,
                        res.getNumero(),
                        cboServicio.getSelectedItem().toString(),
                        txtDesc.getText().trim(),
                        Integer.parseInt(txtCant.getText().trim()),
                        Double.parseDouble(txtPrecio.getText().trim()),
                        LocalDate.now()
                );
                ctrlCon.agregarConsumo(c);
                refrescarVista();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en consumo: " + ex.getMessage());
            }
        });

        btnPrevisualizar.addActionListener(e -> refrescarVista());

        btnCheckOut.addActionListener(e -> {
            Reserva res = (Reserva) cboReservas.getSelectedItem();
            if (res == null) {
                return;
            }
            LiquidacionResultado liq = ctrlCon.realizarCheckOut(res, null);
            mostrarResumen(res, liq);
            JOptionPane.showMessageDialog(this, "Check-Out completado. Habitación " + res.getHabitacion().getNumero() + " pasó a EN_LIMPIEZA.");
        });
        btnPdf.addActionListener(e -> {
            JFileChooser selector = new JFileChooser();
            selector.setSelectedFile(new java.io.File("Comprobante.pdf"));
            if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    java.io.File archivo = exportador.exportarComprobante(
                            null,
                            txtDetalleCuenta.getText(),
                            selector.getSelectedFile()
                    );
                    JOptionPane.showMessageDialog(this, "PDF guardado en: " + archivo.getAbsolutePath());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error al exportar PDF: " + ex.getMessage());
                }
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(tblConsumos), new JScrollPane(txtDetalleCuenta));
        split.setDividerLocation(460);

        getContentPane().add(pnlTop, BorderLayout.NORTH);
        getContentPane().add(split, BorderLayout.CENTER);
        refrescarVista();
        revalidate();
    }

    private void refrescarVista() {
        Reserva res = (Reserva) cboReservas.getSelectedItem();
        if (res == null) {
            return;
        }
        modConsumos.setRowCount(0);
        for (Consumo c : ctrlCon.obtenerConsumosReserva(res.getNumero())) {
            modConsumos.addRow(new Object[]{c.getTipoServicio(), c.getDescripcion(), c.getCantidad(), c.getPrecioUnitario(), c.getSubtotal(), c.getFecha()});
        }
        LiquidacionResultado liq = ctrlCon.previsualizarLiquidacion(res, null);
        mostrarResumen(res, liq);
    }

    private void mostrarResumen(Reserva res, LiquidacionResultado liq) {
        txtDetalleCuenta.setText(
                "=== INKA MAJESTIC HOTELS & SUITES ===\n"
                + "Reserva: " + res.getNumero() + " (" + res.getEstado() + ")\n"
                + "Huésped: " + res.getHuesped().getNombreCompleto() + " [" + res.getHuesped().getCategoria() + "]\n"
                + "Nacionalidad: " + res.getHuesped().getNacionalidad() + " | Domiciliado: " + (res.getHuesped().isDomiciliado() ? "Sí" : "No") + "\n"
                + "Habitación: " + res.getHabitacion().getNumero() + " (" + res.getHabitacion().getTipo() + ")\n"
                + "-----------------------------------------\n"
                + String.format("Subtotal Hospedaje:  S/ %.2f\n", liq.subtotalHospedaje)
                + String.format("Subtotal Consumos:   S/ %.2f\n", liq.subtotalConsumos)
                + String.format("Subtotal General:    S/ %.2f\n", liq.subtotal)
                + String.format("Descuento Categoría: -S/ %.2f\n", liq.descuento)
                + String.format("Base Imponible:      S/ %.2f\n", liq.baseImponible)
                + String.format("IGV (18%%):           S/ %.2f %s\n", liq.igv, liq.exoneradoIgv ? "(EXONERADO SUNAT)" : "")
                + "-----------------------------------------\n"
                + String.format("TOTAL A PAGAR:       S/ %.2f\n", liq.total)
        );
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
