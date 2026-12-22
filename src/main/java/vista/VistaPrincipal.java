/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.*;
import modelo.entidades.Administrador;
import modelo.entidades.Huesped;
import modelo.entidades.Persona;
import modelo.entidades.Recepcionista;

public class VistaPrincipal extends javax.swing.JFrame {

    private Persona usuarioActual;

    public VistaPrincipal() {
        initComponents();
    }

    public VistaPrincipal(Persona usuarioActual) {
        this.usuarioActual = usuarioActual;
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Inka Majestic Hotels & Suites - Panel Principal");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        construirMenuPorRol();
        construirContenido();
        revalidate();
    }

    private void construirMenuPorRol() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Sesión");
        JMenuItem itemCerrarSesion = new JMenuItem("Cerrar Sesión");
        itemCerrarSesion.addActionListener(e -> {
            new VistaLogin().setVisible(true);
            dispose();
        });
        menuArchivo.add(itemCerrarSesion);
        menuBar.add(menuArchivo);

        if (usuarioActual instanceof Administrador) {
            JMenu menuAdmin = new JMenu("Administración");
            JMenuItem mHab = new JMenuItem("Mantenimiento de Habitaciones");
            JMenuItem mTar = new JMenuItem("Tarifas y Temporadas");
            JMenuItem mPer = new JMenuItem("Mantenimiento de Personal");
            JMenuItem mHue = new JMenuItem("Mantenimiento de Huéspedes");
            JMenuItem mRep = new JMenuItem("Reportes Gerenciales");

            mHab.addActionListener(e -> new VistaHabitacion().setVisible(true));
            mTar.addActionListener(e -> new VistaTarifasTemporadas().setVisible(true));
            mPer.addActionListener(e -> new VistaPersonal().setVisible(true));
            mHue.addActionListener(e -> new VistaHuesped().setVisible(true));
            mRep.addActionListener(e -> new VistaReportes().setVisible(true));

            menuAdmin.add(mHab);
            menuAdmin.add(mTar);
            menuAdmin.add(mPer);
            menuAdmin.add(mHue);
            menuAdmin.addSeparator();
            menuAdmin.add(mRep);
            menuBar.add(menuAdmin);
        }

        if (usuarioActual instanceof Recepcionista) {
            JMenu menuRecep = new JMenu("Operaciones Recepción");
            JMenuItem mHue = new JMenuItem("Registro de Huéspedes");
            JMenuItem mRes = new JMenuItem("Reservas y Check-In");
            JMenuItem mChk = new JMenuItem("Consumos y Check-Out");
            JMenuItem mEst = new JMenuItem("Estado de Cuenta");

            mHue.addActionListener(e -> new VistaHuesped().setVisible(true));
            mRes.addActionListener(e -> new VistaReserva(usuarioActual).setVisible(true));
            mChk.addActionListener(e -> new VistaCheckOut().setVisible(true));
            mEst.addActionListener(e -> new VistaEstadoCuenta(usuarioActual).setVisible(true));

            menuRecep.add(mHue);
            menuRecep.add(mRes);
            menuRecep.add(mChk);
            menuRecep.add(mEst);
            menuBar.add(menuRecep);
        }

        if (usuarioActual instanceof Huesped) {
            JMenu menuCliente = new JMenu("Portal Huésped");
            JMenuItem mSol = new JMenuItem("Solicitar Reserva");
            JMenuItem mEst = new JMenuItem("Mi Estado de Cuenta y Disponibilidad");

            mSol.addActionListener(e -> new VistaReserva(usuarioActual).setVisible(true));
            mEst.addActionListener(e -> new VistaEstadoCuenta(usuarioActual).setVisible(true));

            menuCliente.add(mSol);
            menuCliente.add(mEst);
            menuBar.add(menuCliente);
        }

        setJMenuBar(menuBar);
    }

    private void construirContenido() {
        JPanel panel = new JPanel(new BorderLayout());
        String nombre = usuarioActual != null ? usuarioActual.getNombreCompleto() : "Usuario";
        String perfil = usuarioActual != null ? usuarioActual.obtenerPerfil() : "Sin perfil";

        JLabel lblBienvenida = new JLabel(
                "<html><center><h1>Bienvenido, " + nombre + "</h1>"
                + "<p>Perfil activo: <b>" + perfil + "</b></p>"
                + "<p>Sedes: Arequipa &amp; Colca</p></center></html>",
                SwingConstants.CENTER
        );
        lblBienvenida.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panel.add(lblBienvenida, BorderLayout.CENTER);
        getContentPane().add(panel, BorderLayout.CENTER);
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
