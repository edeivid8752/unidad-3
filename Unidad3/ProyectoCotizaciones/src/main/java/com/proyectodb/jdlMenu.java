package com.proyectodb;

import java.awt.*;

public class jdlMenu extends javax.swing.JDialog {
    public jdlMenu(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        resolucionPantalla();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {//GEN-BEGIN:initComponents
        pantalla = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        pantalla.setBackground(new java.awt.Color(0, 153, 255));
        getContentPane().add(pantalla, java.awt.BorderLayout.CENTER);
        jMenu1.setText("Menu");
        jMenuItem1.setText("Cotizacion");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem1);
        jMenuBar1.add(jMenu1);
        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);
        setJMenuBar(jMenuBar1);
        pack();
    }//GEN-END:initComponents

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        // TODO add your handling code here:
        // generar el objet
        jdlCotizacion jcotizacion = new jdlCotizacion();
        this.pantalla.add(jcotizacion);
        // centrar
        Dimension psize = this.pantalla.getSize();
        Dimension pmenu = jcotizacion.getSize();
        // centrar
        jcotizacion.setLocation(psize.width - pmenu.width, psize.height-pmenu.height);
        jcotizacion.setVisible(true);
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    public void resolucionPantalla(){
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(d);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                jdlMenu dialog = new jdlMenu(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    //GEN-BEGIN:variables
    private javax.swing.JDesktopPane pantalla;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenu jMenu2;
    //GEN-END:variables
}
