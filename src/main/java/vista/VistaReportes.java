package vista;

import controlador.ControladorReportes;
import controlador.ControladorReportes.FilaOcupacion;
import java.awt.BorderLayout;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.Huesped;

public class VistaReportes extends javax.swing.JFrame {

    private final ControladorReportes ctrl = new ControladorReportes();

    public VistaReportes() {
        initComponents();
        inicializarLogica();
    }

    private void inicializarLogica() {
        setTitle("Reportes Gerenciales y Auditoría SUNAT");
        setSize(760, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        DefaultTableModel modOcup = new DefaultTableModel(new String[]{"Sede", "Tipo Habitación", "Total", "Ocupadas", "% Ocupación"}, 0);
        for (FilaOcupacion f : ctrl.obtenerOcupacionPorSedeYTipo()) {
            modOcup.addRow(new Object[]{f.sede(), f.tipoHabitacion(), f.totalHabitaciones(), f.ocupadas(), f.porcentajeOcupacion() + "%"});
        }
        tabs.addTab("1. Ocupación por Sede y Tipo", new JScrollPane(new JTable(modOcup)));

        DefaultTableModel modFact = new DefaultTableModel(new String[]{"Rubro / Servicio", "Monto Acumulado (S/)"}, 0);
        Map<String, Double> fact = ctrl.obtenerFacturacionDiariaDiscriminada(null);
        fact.forEach((rubro, monto) -> modFact.addRow(new Object[]{rubro, String.format("%.2f", monto)}));
        tabs.addTab("2. Facturación por Servicio", new JScrollPane(new JTable(modFact)));

        DefaultTableModel modSunat = new DefaultTableModel(new String[]{"Código", "Documento", "Huésped", "Nacionalidad", "Domiciliado"}, 0);
        for (Huesped h : ctrl.obtenerExtranjerosExoneradosSunat()) {
            modSunat.addRow(new Object[]{h.getCodigo(), h.getDocumento(), h.getNombreCompleto(), h.getNacionalidad(), h.isDomiciliado() ? "Sí" : "No"});
        }
        tabs.addTab("3. Exonerados IGV (SUNAT)", new JScrollPane(new JTable(modSunat)));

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
