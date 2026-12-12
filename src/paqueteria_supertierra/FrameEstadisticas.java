/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */

public class FrameEstadisticas extends javax.swing.JFrame {

    private final javax.swing.Timer temporizador;

    public FrameEstadisticas(Centro centro) {
        initComponents();
        setLocationRelativeTo(null);
        temporizador = new javax.swing.Timer(500, e -> txtEstadisticas.setText(centro.textoEstadisticas()));
        temporizador.start();
    }

    @Override
    public void dispose() {
        temporizador.stop();
        super.dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrEstadisticas = new javax.swing.JScrollPane();
        txtEstadisticas = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Estadísticas");

        txtEstadisticas.setColumns(32);
        txtEstadisticas.setRows(14);
        txtEstadisticas.setEditable(false);
        txtEstadisticas.setFont(new java.awt.Font("Monospaced", 0, 16));
        scrEstadisticas.setViewportView(txtEstadisticas);

        getContentPane().add(scrEstadisticas, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane scrEstadisticas;
    private javax.swing.JTextArea txtEstadisticas;
    // End of variables declaration//GEN-END:variables
}
