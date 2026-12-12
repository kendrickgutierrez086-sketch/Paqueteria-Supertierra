/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */

public class FramePrincipal extends javax.swing.JFrame {

    private final Centro centro = new Centro();
    private FrameEstadisticas ventanaEstadisticas;

    public FramePrincipal() {
        initComponents();
        setLocationRelativeTo(null);
        new javax.swing.Timer(300, e -> actualizar()).start();
    }

    private void actualizar() {
        txtRecepcion.setText(centro.recepcion.texto(1));
        txtAlmacen.setText(centro.almacen.texto(3));
        txtClasificacion.setText(centro.clasificacion.texto(2));
        txtEmpaquetado.setText(centro.empaquetado.texto(2));
        txtExpedicion.setText(centro.expedicion.texto(4));
        txtTrabajadores.setText(centro.textoTrabajadores());

        mostrarBarra(barRecepcion, centro.recepcion);
        mostrarBarra(barAlmacen, centro.almacen);
        mostrarBarra(barClasificacion, centro.clasificacion);
        mostrarBarra(barEmpaquetado, centro.empaquetado);
        mostrarBarra(barExpedicion, centro.expedicion);

        Repartidor[] r = centro.getRepartidores();
        lblRep1.setText(r[0].resumen());
        lblRep2.setText(r[1].resumen());
        lblRep3.setText(r[2].resumen());
        lblRep4.setText(r[3].resumen());

        txtRegistro.setText(centro.textoRegistro());
        txtRegistro.setCaretPosition(txtRegistro.getText().length());
    }

    private void mostrarBarra(javax.swing.JProgressBar barra, ZonaLogistica zona) {
        int n = zona.tamano();
        barra.setMaximum(zona.getCapacidad());
        barra.setValue(n);
        barra.setString(n + " / " + zona.getCapacidad());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelControles = new javax.swing.JPanel();
        btnIniciar = new javax.swing.JButton();
        btnPausar = new javax.swing.JButton();
        btnReanudar = new javax.swing.JButton();
        btnDetener = new javax.swing.JButton();
        btnReiniciar = new javax.swing.JButton();
        btnEstadisticas = new javax.swing.JButton();
        panelCentro = new javax.swing.JPanel();
        panelZonas = new javax.swing.JPanel();
        panelRecepcion = new javax.swing.JPanel();
        scrRecepcion = new javax.swing.JScrollPane();
        txtRecepcion = new javax.swing.JTextArea();
        barRecepcion = new javax.swing.JProgressBar();
        panelAlmacen = new javax.swing.JPanel();
        scrAlmacen = new javax.swing.JScrollPane();
        txtAlmacen = new javax.swing.JTextArea();
        barAlmacen = new javax.swing.JProgressBar();
        panelClasificacion = new javax.swing.JPanel();
        scrClasificacion = new javax.swing.JScrollPane();
        txtClasificacion = new javax.swing.JTextArea();
        barClasificacion = new javax.swing.JProgressBar();
        panelEmpaquetado = new javax.swing.JPanel();
        scrEmpaquetado = new javax.swing.JScrollPane();
        txtEmpaquetado = new javax.swing.JTextArea();
        barEmpaquetado = new javax.swing.JProgressBar();
        panelExpedicion = new javax.swing.JPanel();
        scrExpedicion = new javax.swing.JScrollPane();
        txtExpedicion = new javax.swing.JTextArea();
        barExpedicion = new javax.swing.JProgressBar();
        panelTrabajadores = new javax.swing.JPanel();
        scrTrabajadores = new javax.swing.JScrollPane();
        txtTrabajadores = new javax.swing.JTextArea();
        panelRepartidores = new javax.swing.JPanel();
        lblRep1 = new javax.swing.JLabel();
        lblRep2 = new javax.swing.JLabel();
        lblRep3 = new javax.swing.JLabel();
        lblRep4 = new javax.swing.JLabel();
        panelRegistro = new javax.swing.JPanel();
        scrRegistro = new javax.swing.JScrollPane();
        txtRegistro = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Centro Logístico");

        btnIniciar.setText("INICIAR");
        btnIniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarActionPerformed(evt);
            }
        });
        panelControles.add(btnIniciar);

        btnPausar.setText("PAUSAR");
        btnPausar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPausarActionPerformed(evt);
            }
        });
        panelControles.add(btnPausar);

        btnReanudar.setText("REANUDAR");
        btnReanudar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReanudarActionPerformed(evt);
            }
        });
        panelControles.add(btnReanudar);

        btnDetener.setText("DETENER");
        btnDetener.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDetenerActionPerformed(evt);
            }
        });
        panelControles.add(btnDetener);

        btnReiniciar.setText("REINICIAR");
        btnReiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReiniciarActionPerformed(evt);
            }
        });
        panelControles.add(btnReiniciar);

        btnEstadisticas.setText("ESTADÍSTICAS");
        btnEstadisticas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEstadisticasActionPerformed(evt);
            }
        });
        panelControles.add(btnEstadisticas);

        getContentPane().add(panelControles, java.awt.BorderLayout.NORTH);

        panelCentro.setLayout(new java.awt.BorderLayout());

        panelZonas.setLayout(new java.awt.GridLayout(2, 3, 5, 5));

        panelRecepcion.setBorder(javax.swing.BorderFactory.createTitledBorder("Recepción"));
        panelRecepcion.setLayout(new java.awt.BorderLayout());

        txtRecepcion.setColumns(22);
        txtRecepcion.setRows(8);
        txtRecepcion.setEditable(false);
        scrRecepcion.setViewportView(txtRecepcion);

        panelRecepcion.add(scrRecepcion, java.awt.BorderLayout.CENTER);

        barRecepcion.setStringPainted(true);
        panelRecepcion.add(barRecepcion, java.awt.BorderLayout.SOUTH);

        panelZonas.add(panelRecepcion);

        panelAlmacen.setBorder(javax.swing.BorderFactory.createTitledBorder("Almacén"));
        panelAlmacen.setLayout(new java.awt.BorderLayout());

        txtAlmacen.setColumns(22);
        txtAlmacen.setRows(8);
        txtAlmacen.setEditable(false);
        scrAlmacen.setViewportView(txtAlmacen);

        panelAlmacen.add(scrAlmacen, java.awt.BorderLayout.CENTER);

        barAlmacen.setStringPainted(true);
        panelAlmacen.add(barAlmacen, java.awt.BorderLayout.SOUTH);

        panelZonas.add(panelAlmacen);

        panelClasificacion.setBorder(javax.swing.BorderFactory.createTitledBorder("Clasificación"));
        panelClasificacion.setLayout(new java.awt.BorderLayout());

        txtClasificacion.setColumns(22);
        txtClasificacion.setRows(8);
        txtClasificacion.setEditable(false);
        scrClasificacion.setViewportView(txtClasificacion);

        panelClasificacion.add(scrClasificacion, java.awt.BorderLayout.CENTER);

        barClasificacion.setStringPainted(true);
        panelClasificacion.add(barClasificacion, java.awt.BorderLayout.SOUTH);

        panelZonas.add(panelClasificacion);

        panelEmpaquetado.setBorder(javax.swing.BorderFactory.createTitledBorder("Empaquetado"));
        panelEmpaquetado.setLayout(new java.awt.BorderLayout());

        txtEmpaquetado.setColumns(22);
        txtEmpaquetado.setRows(8);
        txtEmpaquetado.setEditable(false);
        scrEmpaquetado.setViewportView(txtEmpaquetado);

        panelEmpaquetado.add(scrEmpaquetado, java.awt.BorderLayout.CENTER);

        barEmpaquetado.setStringPainted(true);
        panelEmpaquetado.add(barEmpaquetado, java.awt.BorderLayout.SOUTH);

        panelZonas.add(panelEmpaquetado);

        panelExpedicion.setBorder(javax.swing.BorderFactory.createTitledBorder("Expedición"));
        panelExpedicion.setLayout(new java.awt.BorderLayout());

        txtExpedicion.setColumns(22);
        txtExpedicion.setRows(8);
        txtExpedicion.setEditable(false);
        scrExpedicion.setViewportView(txtExpedicion);

        panelExpedicion.add(scrExpedicion, java.awt.BorderLayout.CENTER);

        barExpedicion.setStringPainted(true);
        panelExpedicion.add(barExpedicion, java.awt.BorderLayout.SOUTH);

        panelZonas.add(panelExpedicion);

        panelTrabajadores.setBorder(javax.swing.BorderFactory.createTitledBorder("Trabajadores"));
        panelTrabajadores.setLayout(new java.awt.BorderLayout());

        txtTrabajadores.setColumns(22);
        txtTrabajadores.setRows(8);
        txtTrabajadores.setEditable(false);
        scrTrabajadores.setViewportView(txtTrabajadores);

        panelTrabajadores.add(scrTrabajadores, java.awt.BorderLayout.CENTER);

        panelZonas.add(panelTrabajadores);

        panelCentro.add(panelZonas, java.awt.BorderLayout.CENTER);

        panelRepartidores.setBorder(javax.swing.BorderFactory.createTitledBorder("Repartidores"));
        panelRepartidores.setPreferredSize(new java.awt.Dimension(100, 130));
        panelRepartidores.setLayout(new java.awt.GridLayout(1, 4, 5, 5));

        lblRep1.setText("Repartidor 1");
        lblRep1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRep1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        panelRepartidores.add(lblRep1);

        lblRep2.setText("Repartidor 2");
        lblRep2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRep2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        panelRepartidores.add(lblRep2);

        lblRep3.setText("Repartidor 3");
        lblRep3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRep3.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        panelRepartidores.add(lblRep3);

        lblRep4.setText("Repartidor 4");
        lblRep4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRep4.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        panelRepartidores.add(lblRep4);

        panelCentro.add(panelRepartidores, java.awt.BorderLayout.SOUTH);

        getContentPane().add(panelCentro, java.awt.BorderLayout.CENTER);

        panelRegistro.setBorder(javax.swing.BorderFactory.createTitledBorder("Registro del sistema"));
        panelRegistro.setPreferredSize(new java.awt.Dimension(100, 160));
        panelRegistro.setLayout(new java.awt.BorderLayout());

        txtRegistro.setColumns(40);
        txtRegistro.setRows(6);
        txtRegistro.setEditable(false);
        txtRegistro.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        scrRegistro.setViewportView(txtRegistro);

        panelRegistro.add(scrRegistro, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelRegistro, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        centro.iniciar();
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void btnPausarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPausarActionPerformed
        centro.pausar();
    }//GEN-LAST:event_btnPausarActionPerformed

    private void btnReanudarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReanudarActionPerformed
        centro.reanudar();
    }//GEN-LAST:event_btnReanudarActionPerformed

    private void btnDetenerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetenerActionPerformed
        centro.detener();
    }//GEN-LAST:event_btnDetenerActionPerformed

    private void btnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciarActionPerformed
        centro.reiniciar();
    }//GEN-LAST:event_btnReiniciarActionPerformed

    private void btnEstadisticasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadisticasActionPerformed
        if (ventanaEstadisticas == null || !ventanaEstadisticas.isDisplayable()) {
            ventanaEstadisticas = new FrameEstadisticas(centro);
        }
        ventanaEstadisticas.setVisible(true);
    }//GEN-LAST:event_btnEstadisticasActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FramePrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar barAlmacen;
    private javax.swing.JProgressBar barClasificacion;
    private javax.swing.JProgressBar barEmpaquetado;
    private javax.swing.JProgressBar barExpedicion;
    private javax.swing.JProgressBar barRecepcion;
    private javax.swing.JButton btnDetener;
    private javax.swing.JButton btnEstadisticas;
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnPausar;
    private javax.swing.JButton btnReanudar;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JLabel lblRep1;
    private javax.swing.JLabel lblRep2;
    private javax.swing.JLabel lblRep3;
    private javax.swing.JLabel lblRep4;
    private javax.swing.JPanel panelAlmacen;
    private javax.swing.JPanel panelCentro;
    private javax.swing.JPanel panelClasificacion;
    private javax.swing.JPanel panelControles;
    private javax.swing.JPanel panelEmpaquetado;
    private javax.swing.JPanel panelExpedicion;
    private javax.swing.JPanel panelRecepcion;
    private javax.swing.JPanel panelRegistro;
    private javax.swing.JPanel panelRepartidores;
    private javax.swing.JPanel panelTrabajadores;
    private javax.swing.JPanel panelZonas;
    private javax.swing.JScrollPane scrAlmacen;
    private javax.swing.JScrollPane scrClasificacion;
    private javax.swing.JScrollPane scrEmpaquetado;
    private javax.swing.JScrollPane scrExpedicion;
    private javax.swing.JScrollPane scrRecepcion;
    private javax.swing.JScrollPane scrRegistro;
    private javax.swing.JScrollPane scrTrabajadores;
    private javax.swing.JTextArea txtAlmacen;
    private javax.swing.JTextArea txtClasificacion;
    private javax.swing.JTextArea txtEmpaquetado;
    private javax.swing.JTextArea txtExpedicion;
    private javax.swing.JTextArea txtRecepcion;
    private javax.swing.JTextArea txtRegistro;
    private javax.swing.JTextArea txtTrabajadores;
    // End of variables declaration//GEN-END:variables
}
