
package vista;

import controlador.ControladorHoteleria;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Personal;

public class VistaPersonal extends javax.swing.JFrame {

    private final ControladorHoteleria ctrl = new ControladorHoteleria();
    private DefaultTableModel modelo;

    public VistaPersonal() {
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Mantenimiento de Personal");
        setSize(720, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JPanel pnlForm = new JPanel(new GridLayout(4, 4, 8, 8));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Nuevo Personal"));

        JTextField txtCodigo = new JTextField("PER-0" + (ctrl.listarPersonal().size() + 1));
        JTextField txtDni = new JTextField();
        JTextField txtNombres = new JTextField();
        JTextField txtApellidos = new JTextField();
        JTextField txtCorreo = new JTextField();
        JPasswordField txtClave = new JPasswordField();
        JComboBox<String> cboRol = new JComboBox<>(new String[]{"RECEPCIONISTA", "ADMINISTRADOR"});
        JButton btnRegistrar = new JButton("Registrar Personal");

        pnlForm.add(new JLabel("Código:")); pnlForm.add(txtCodigo);
        pnlForm.add(new JLabel("DNI:")); pnlForm.add(txtDni);
        pnlForm.add(new JLabel("Nombres:")); pnlForm.add(txtNombres);
        pnlForm.add(new JLabel("Apellidos:")); pnlForm.add(txtApellidos);
        pnlForm.add(new JLabel("Correo:")); pnlForm.add(txtCorreo);
        pnlForm.add(new JLabel("Contraseña:")); pnlForm.add(txtClave);
        pnlForm.add(new JLabel("Rol:")); pnlForm.add(cboRol);
        pnlForm.add(new JLabel()); pnlForm.add(btnRegistrar);

        modelo = new DefaultTableModel(new String[]{"Código", "DNI", "Nombre Completo", "Correo", "Rol"}, 0);
        JTable tabla = new JTable(modelo);

        btnRegistrar.addActionListener(e -> {
            boolean ok = ctrl.registrarPersonal(
                    txtCodigo.getText().trim(), txtDni.getText().trim(),
                    txtNombres.getText().trim(), txtApellidos.getText().trim(),
                    txtCorreo.getText().trim(), new String(txtClave.getPassword()),
                    cboRol.getSelectedItem().toString()
            );
            if (ok) {
                cargarTabla();
                JOptionPane.showMessageDialog(this, "Personal registrado.");
            }
        });

        getContentPane().add(pnlForm, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(tabla), BorderLayout.CENTER);
        cargarTabla();
        revalidate();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Personal p : ctrl.listarPersonal()) {
            modelo.addRow(new Object[]{p.getCodigo(), p.getDocumento(), p.getNombreCompleto(), p.getCorreo(), p.getRol()});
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
