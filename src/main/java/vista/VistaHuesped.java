package vista;

import controlador.ControladorHoteleria;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Huesped;

public class VistaHuesped extends javax.swing.JFrame {

    private final ControladorHoteleria ctrl = new ControladorHoteleria();
    private DefaultTableModel modelo;

    public VistaHuesped() {
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Mantenimiento de Huéspedes");
        setSize(820, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JPanel pnlForm = new JPanel(new GridLayout(5, 4, 8, 8));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Datos del Huésped"));

        JTextField txtCodigo = new JTextField("HUE-0" + (ctrl.listarHuespedes().size() + 1));
        JTextField txtDoc = new JTextField();
        JTextField txtNombres = new JTextField();
        JTextField txtApellidos = new JTextField();
        JTextField txtCorreo = new JTextField();
        JTextField txtTel = new JTextField();
        JTextField txtNac = new JTextField("PERU");
        JCheckBox chkDom = new JCheckBox("Domiciliado", true);
        JComboBox<String> cboCat = new JComboBox<>(new String[]{"REGULAR", "FRECUENTE", "VIP"});
        JButton btnGuardar = new JButton("Registrar Huésped");

        pnlForm.add(new JLabel("Código:"));
        pnlForm.add(txtCodigo);
        pnlForm.add(new JLabel("DNI/Pasaporte:"));
        pnlForm.add(txtDoc);
        pnlForm.add(new JLabel("Nombres:"));
        pnlForm.add(txtNombres);
        pnlForm.add(new JLabel("Apellidos:"));
        pnlForm.add(txtApellidos);
        pnlForm.add(new JLabel("Correo:"));
        pnlForm.add(txtCorreo);
        pnlForm.add(new JLabel("Teléfono:"));
        pnlForm.add(txtTel);
        pnlForm.add(new JLabel("Nacionalidad:"));
        pnlForm.add(txtNac);
        pnlForm.add(chkDom);
        pnlForm.add(cboCat);
        pnlForm.add(new JLabel());
        pnlForm.add(btnGuardar);

        modelo = new DefaultTableModel(new String[]{"Código", "Documento", "Nombre", "Nacionalidad", "Domiciliado", "Categoría"}, 0);
        JTable tabla = new JTable(modelo);

        btnGuardar.addActionListener(e -> {
            Huesped h = new Huesped(
                    txtCodigo.getText().trim(), txtDoc.getText().trim(),
                    txtNombres.getText().trim(), txtApellidos.getText().trim(),
                    txtCorreo.getText().trim(), txtTel.getText().trim(),
                    txtNac.getText().trim(), chkDom.isSelected(), cboCat.getSelectedItem().toString()
            );
            if (ctrl.registrarHuesped(h)) {
                cargarTabla();
                JOptionPane.showMessageDialog(this, "Huésped registrado.");
            } else {
                JOptionPane.showMessageDialog(this, "Documento inválido o duplicado.");
            }
        });

        getContentPane().add(pnlForm, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(tabla), BorderLayout.CENTER);
        cargarTabla();
        revalidate();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Huesped h : ctrl.listarHuespedes()) {
            modelo.addRow(new Object[]{
                h.getCodigo(), h.getDocumento(), h.getNombreCompleto(),
                h.getNacionalidad(), h.isDomiciliado() ? "Sí" : "No", h.getCategoria()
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
