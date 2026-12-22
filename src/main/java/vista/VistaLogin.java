/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import controlador.ControladorHoteleria;
import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;
import modelo.entidades.Huesped;
import modelo.entidades.Persona;
import util.excepciones.CredencialesInvalidasException;

/**
 *
 * @author Nocturno
 */
public class VistaLogin extends javax.swing.JFrame {

    private final ControladorHoteleria ctrlHotel = new ControladorHoteleria();
    private JTextField txtCorreo;
    private JPasswordField txtClave;
    private boolean bdLista = false;
    public VistaLogin() {
        initComponents();
        try {
            util.ConexionBD.getConexion();
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "No se pudo conectar a la base de datos SQLite:\n" + ex.getMessage(),
                    "Error de BD",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Inka Majestic Hotels & Suites - Acceso al Sistema");
        setSize(460, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        // TAB 1: INICIAR SESIÓN
        JPanel pnlLogin = new JPanel(new BorderLayout(10, 10));
        pnlLogin.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitulo = new JLabel("INKA MAJESTIC HOTELS & SUITES", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 15));
        pnlLogin.add(lblTitulo, BorderLayout.NORTH);

        JPanel pnlCampos = new JPanel(new GridLayout(3, 2, 8, 8));
        txtCorreo = new JTextField("admin@inkamajestic.pe");
        txtClave = new JPasswordField("1234");
        pnlCampos.add(new JLabel("Correo:"));
        pnlCampos.add(txtCorreo);
        pnlCampos.add(new JLabel("Contraseña / Documento:"));
        pnlCampos.add(txtClave);
        pnlCampos.add(new JLabel("Pruebas:"));
        pnlCampos.add(new JLabel("<html><small>admin@inkamajestic.pe / 1234<br>recepcion@inkamajestic.pe / 1234<br>sarah@mail.com / P1234567</small></html>"));
        pnlLogin.add(pnlCampos, BorderLayout.CENTER);

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.addActionListener(e -> iniciarSesion());
        pnlLogin.add(btnIngresar, BorderLayout.SOUTH);

        // TAB 2: REGISTRO RÁPIDO HUÉSPED NUEVO
        JPanel pnlRegistro = new JPanel(new GridLayout(7, 2, 6, 6));
        pnlRegistro.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        JTextField txtDoc = new JTextField();
        JTextField txtNom = new JTextField();
        JTextField txtApe = new JTextField();
        JTextField txtMail = new JTextField();
        JTextField txtTel = new JTextField();
        JTextField txtNac = new JTextField("PERU");
        JCheckBox chkDom = new JCheckBox("Domiciliado en Perú", true);
        JButton btnRegistrar = new JButton("Registrar Huésped");

        pnlRegistro.add(new JLabel("DNI / Pasaporte:"));
        pnlRegistro.add(txtDoc);
        pnlRegistro.add(new JLabel("Nombres:"));
        pnlRegistro.add(txtNom);
        pnlRegistro.add(new JLabel("Apellidos:"));
        pnlRegistro.add(txtApe);
        pnlRegistro.add(new JLabel("Correo:"));
        pnlRegistro.add(txtMail);
        pnlRegistro.add(new JLabel("Teléfono:"));
        pnlRegistro.add(txtTel);
        pnlRegistro.add(new JLabel("Nacionalidad:"));
        pnlRegistro.add(txtNac);
        pnlRegistro.add(chkDom);
        pnlRegistro.add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {
            String cod = "HUE-" + (ctrlHotel.listarHuespedes().size() + 1);
            Huesped nuevo = new Huesped(cod, txtDoc.getText(), txtNom.getText(), txtApe.getText(),
                    txtMail.getText(), txtTel.getText(), txtNac.getText(), chkDom.isSelected(), "REGULAR");
            if (ctrlHotel.registrarHuesped(nuevo)) {
                JOptionPane.showMessageDialog(this, "Huésped registrado. Ingrese con su correo y DNI/Pasaporte.");
                txtCorreo.setText(nuevo.getCorreo());
                txtClave.setText(nuevo.getDocumento());
                tabs.setSelectedIndex(0);
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar (verifique documento duplicado).");
            }
        });

        tabs.addTab("Iniciar Sesión", pnlLogin);
        tabs.addTab("Nuevo Huésped", pnlRegistro);
        getContentPane().add(tabs, BorderLayout.CENTER);
        revalidate();
    }

    private void iniciarSesion() {
        try {
            Persona usuario = ctrlHotel.autenticar(txtCorreo.getText(), new String(txtClave.getPassword()));
            new VistaPrincipal(usuario).setVisible(true);
            dispose();
        } catch (CredencialesInvalidasException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Acceso Denegado", JOptionPane.ERROR_MESSAGE);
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

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VistaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VistaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VistaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VistaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VistaLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
