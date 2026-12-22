
package vista;

import controlador.ControladorHoteleria;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class VistaTarifasTemporadas extends javax.swing.JFrame {

    private final ControladorHoteleria ctrl = new ControladorHoteleria();

    public VistaTarifasTemporadas() {
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Mantenimiento de Tarifas y Temporadas");
        setSize(520, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JTextField txtSimple = new JTextField(String.valueOf(ctrl.getTarifaBase("SIMPLE")));
        JTextField txtMatrimonial = new JTextField(String.valueOf(ctrl.getTarifaBase("MATRIMONIAL")));
        JTextField txtSuite = new JTextField(String.valueOf(ctrl.getTarifaBase("SUITE EJECUTIVA")));
        JTextField txtRecargo = new JTextField(String.valueOf(ctrl.getRecargoTemporadaAltaPorcentaje()));
        JLabel lblReglas = new JLabel("<html>Temporada Alta: Jun–Sep (+25%)<br>Frecuente: 5% | VIP: 10%</html>");
        JButton btnGuardar = new JButton("Guardar Cambios");

        panel.add(new JLabel("Tarifa Base Simple (S/):")); panel.add(txtSimple);
        panel.add(new JLabel("Tarifa Base Matrimonial (S/):")); panel.add(txtMatrimonial);
        panel.add(new JLabel("Tarifa Base Suite Ejecutiva (S/):")); panel.add(txtSuite);
        panel.add(new JLabel("Recargo Temporada Alta (%):")); panel.add(txtRecargo);
        panel.add(new JLabel("Políticas vigentes:")); panel.add(lblReglas);
        panel.add(new JLabel()); panel.add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            try {
                ctrl.actualizarTarifaBase("SIMPLE", Double.parseDouble(txtSimple.getText()));
                ctrl.actualizarTarifaBase("MATRIMONIAL", Double.parseDouble(txtMatrimonial.getText()));
                ctrl.actualizarTarifaBase("SUITE EJECUTIVA", Double.parseDouble(txtSuite.getText()));
                ctrl.setRecargoTemporadaAltaPorcentaje(Double.parseDouble(txtRecargo.getText()));
                JOptionPane.showMessageDialog(this, "Tarifas actualizadas correctamente.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos.");
            }
        });

        getContentPane().add(panel, BorderLayout.CENTER);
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
