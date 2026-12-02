package com.proyectodb;

import java.sql.ResultSet;
import java.util.Calendar;
import javax.swing.JOptionPane;

public class jdlCotizacion extends javax.swing.JInternalFrame {
    public jdlCotizacion() {
        initComponents();
        this.setSize(1000, 700);
        this.limpiar();
        this.deshabilitar();
        this.llenarTabla(0);
    }

    public void limpiar(){
        this.jdcFecha.setDate(Calendar.getInstance().getTime());  // se agrego esta linea
        this.lblId.setText("");
        this.txtDescripcion.setText("");
        this.txtNumCotizacion.setText("");
        this.txtPrecio.setText("");
        this.rdb12.setSelected(true);
        this.spnPorcentaje.setValue(0.0); // Se agrego esta linea
        this.lblPagoInicial.setText("$ 0.0");
        this.lblPagoMensual.setText("$ 0.0");
        this.lblTotalFin.setText("$ 0.0");
        this.txtNumCotizacion.requestFocus();
    }

    public void habilitar(){
        this.txtNumCotizacion.setEnabled(true);// Se agreggo esta linea
        this.txtDescripcion.setEnabled(true);
        this.txtPrecio.setEnabled(true);
        this.spnPorcentaje.setEnabled(true);// Se agrego esta linea
        this.rdb12.setEnabled(true);
        this.rdb24.setEnabled(true);
        this.rdb36.setEnabled(true);
        this.rdb48.setEnabled(true);
        this.btnGuardar.setEnabled(true);
        this.btnHabilitar.setEnabled(false); // se agrego
        this.btnDeshabilitar.setEnabled(true);
    }

    public void deshabilitar(){
        this.txtNumCotizacion.setEnabled(!true); //Se agrego esta linea
        this.txtDescripcion.setEnabled(!true);
        this.txtPrecio.setEnabled(!true);
        this.spnPorcentaje.setEnabled(!true); // se agrego esta linea
        this.rdb12.setEnabled(!true);
        this.rdb24.setEnabled(!true);
        this.rdb36.setEnabled(!true);
        this.rdb48.setEnabled(!true);
        this.btnGuardar.setEnabled(!true);
        this.btnDeshabilitar.setEnabled(false);
        this.btnHabilitar.setEnabled(false);
    }

    public boolean validar(){
        boolean exito = false;
        if(this.txtNumCotizacion.getText().isEmpty() || this.txtDescripcion.getText().isEmpty() ||
            this.txtNumCotizacion.getText().isEmpty() ||
            this.txtPrecio.getText().isEmpty()) exito = false;
        else exito = true;
        return exito;
    }

    public Cotizacion llenarObjeto(){
        int plazos=0;
        Cotizacion con = new Cotizacion();
        // se agrego esta esta linea
        if(!this.lblId.getText().isEmpty()) con.setIdCotizacion(Integer.parseInt(this.lblId.getText()));
        con.setNumCotizacion(this.txtNumCotizacion.getText());
        con.setDescripcion(this.txtDescripcion.getText());
        con.setPrecio(Float.parseFloat(this.txtPrecio.getText()));
        con.setPorcentaje(Float.parseFloat(this.spnPorcentaje.getValue().toString()));

        // fechas
        java.util.Date fecha = this.jdcFecha.getDate();
        con.setFecha(new java.sql.Date(fecha.getTime()));

        if(this.rdb12.isSelected())plazos=12;
        if(this.rdb24.isSelected())plazos=24;
        if(this.rdb36.isSelected())plazos=36;
        if(this.rdb48.isSelected())plazos=48;
        con.setPlazos(plazos);
        return con;
    }

    public void mostrarDatos(Cotizacion con){
        this.lblId.setText(String.valueOf(con.getIdCotizacion()));
        this.txtNumCotizacion.setText(con.getNumCotizacion());
        this.txtDescripcion.setText(con.getDescripcion());
        this.txtPrecio.setText(String.valueOf(con.getPrecio()));
        this.spnPorcentaje.setValue((double) con.getPorcentaje());
        switch(con.getPlazos()){
            case 12: this.rdb12.setSelected(true);break;
            case 24: this.rdb24.setSelected(true);break;
            case 36: this.rdb36.setSelected(true);break;
            case 48: this.rdb48.setSelected(true);break;
        }
        this.jdcFecha.setDate(con.getFecha());
        this.lblPagoInicial.setText(String.valueOf(con.calcularPagoInicial()));
        this.lblTotalFin.setText(String.valueOf(con.calcularTotalFin()));
        this.lblPagoMensual.setText(String.valueOf(con.calcularPagoMensual()));
    }

    void mostrarMensaje(String msg,String titulo){
        JOptionPane.showMessageDialog(this,msg,titulo,JOptionPane.INFORMATION_MESSAGE);
    }

    public void llenarTabla(int status){
        CotizacionDb db = new CotizacionDb();
        ResultSet rs;
        if(status==0){
            // mostrar Activos
            rs=db.buscarActivos();
            db.mostrarTabla(rs,tbDatos);
        }
        if(status==1){
            // mostrar Activos
            rs=db.buscarNoActivos();
            db.mostrarTabla(rs,tbDatos);
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {//GEN-BEGIN:initComponents
        buttonGroup1 = new javax.swing.ButtonGroup();
        lblNumCotizacion = new javax.swing.JLabel();
        txtNumCotizacion = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        lblId = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        jdcFecha = new com.toedter.calendar.JDateChooser();
        lblDescripcion = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        lblPorcentaje = new javax.swing.JLabel();
        spnPorcentaje = new javax.swing.JSpinner();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblPlazos = new javax.swing.JLabel();
        rdb12 = new javax.swing.JRadioButton();
        rdb24 = new javax.swing.JRadioButton();
        rdb36 = new javax.swing.JRadioButton();
        rdb48 = new javax.swing.JRadioButton();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnDeshabilitar = new javax.swing.JButton();
        btnHabilitar = new javax.swing.JButton();
        pnlPagos = new javax.swing.JPanel();
        lblTituloInicial = new javax.swing.JLabel();
        lblTituloTotal = new javax.swing.JLabel();
        lblTituloMensual = new javax.swing.JLabel();
        lblPagoInicial = new javax.swing.JLabel();
        lblTotalFin = new javax.swing.JLabel();
        lblPagoMensual = new javax.swing.JLabel();
        lblMisCotizaciones = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbDatos = new javax.swing.JTable();
        btnLimpiar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle(":: Cotizacion ::");
        getContentPane().setLayout(null);
        lblNumCotizacion.setText("Num. Cotización");
        lblNumCotizacion.setFont(new java.awt.Font("Dialog", 1, 16));
        getContentPane().add(lblNumCotizacion);
        lblNumCotizacion.setBounds(35, 40, 145, 25);
        getContentPane().add(txtNumCotizacion);
        txtNumCotizacion.setBounds(192, 40, 140, 25);
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        getContentPane().add(btnBuscar);
        btnBuscar.setBounds(345, 37, 110, 32);
        lblId.setText("");
        getContentPane().add(lblId);
        lblId.setBounds(465, 40, 70, 25);
        lblFecha.setText("Fecha");
        lblFecha.setFont(new java.awt.Font("Dialog", 1, 16));
        getContentPane().add(lblFecha);
        lblFecha.setBounds(555, 22, 60, 25);
        getContentPane().add(jdcFecha);
        jdcFecha.setBounds(625, 22, 220, 26);
        lblDescripcion.setText("Descripción");
        lblDescripcion.setFont(new java.awt.Font("Dialog", 1, 16));
        getContentPane().add(lblDescripcion);
        lblDescripcion.setBounds(35, 77, 145, 25);
        getContentPane().add(txtDescripcion);
        txtDescripcion.setBounds(192, 77, 380, 25);
        lblPorcentaje.setText("Porcentaje");
        lblPorcentaje.setFont(new java.awt.Font("Dialog", 1, 16));
        getContentPane().add(lblPorcentaje);
        lblPorcentaje.setBounds(35, 114, 145, 25);
        spnPorcentaje.setModel(new javax.swing.SpinnerNumberModel(0.0, 0.0, 100.0, 1.0));
        getContentPane().add(spnPorcentaje);
        spnPorcentaje.setBounds(192, 114, 85, 25);
        lblPrecio.setText("Precio");
        lblPrecio.setFont(new java.awt.Font("Dialog", 1, 16));
        getContentPane().add(lblPrecio);
        lblPrecio.setBounds(35, 151, 145, 25);
        getContentPane().add(txtPrecio);
        txtPrecio.setBounds(192, 151, 140, 25);
        lblPlazos.setText("Plazos");
        lblPlazos.setFont(new java.awt.Font("Dialog", 1, 16));
        getContentPane().add(lblPlazos);
        lblPlazos.setBounds(35, 191, 145, 25);
        rdb12.setText("12 Meses");
        buttonGroup1.add(rdb12);
        rdb12.setSelected(true);
        getContentPane().add(rdb12);
        rdb12.setBounds(185, 191, 125, 26);
        rdb24.setText("24 Meses");
        buttonGroup1.add(rdb24);
        getContentPane().add(rdb24);
        rdb24.setBounds(315, 191, 125, 26);
        rdb36.setText("36 Meses");
        buttonGroup1.add(rdb36);
        getContentPane().add(rdb36);
        rdb36.setBounds(445, 191, 125, 26);
        rdb48.setText("48 Meses");
        buttonGroup1.add(rdb48);
        getContentPane().add(rdb48);
        rdb48.setBounds(575, 191, 125, 26);
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        getContentPane().add(btnNuevo);
        btnNuevo.setBounds(755, 65, 155, 43);
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        getContentPane().add(btnGuardar);
        btnGuardar.setBounds(755, 145, 155, 43);
        btnDeshabilitar.setText("Deshabilitar");
        btnDeshabilitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeshabilitarActionPerformed(evt);
            }
        });
        getContentPane().add(btnDeshabilitar);
        btnDeshabilitar.setBounds(755, 208, 155, 43);
        btnHabilitar.setText("Habilitar");
        btnHabilitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHabilitarActionPerformed(evt);
            }
        });
        getContentPane().add(btnHabilitar);
        btnHabilitar.setBounds(755, 262, 155, 43);
        pnlPagos.setBackground(new java.awt.Color(201, 201, 250));
        pnlPagos.setLayout(null);
        getContentPane().add(pnlPagos);
        pnlPagos.setBounds(46, 246, 660, 108);
        lblTituloInicial.setText("Pago Inicial");
        lblTituloInicial.setFont(new java.awt.Font("Dialog", 1, 16));
        lblTituloInicial.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlPagos.add(lblTituloInicial);
        lblTituloInicial.setBounds(36, 15, 170, 28);
        lblTituloTotal.setText("Total a Financiar");
        lblTituloTotal.setFont(new java.awt.Font("Dialog", 1, 16));
        lblTituloTotal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlPagos.add(lblTituloTotal);
        lblTituloTotal.setBounds(240, 15, 170, 28);
        lblTituloMensual.setText("Pago Mensual");
        lblTituloMensual.setFont(new java.awt.Font("Dialog", 1, 16));
        lblTituloMensual.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlPagos.add(lblTituloMensual);
        lblTituloMensual.setBounds(460, 15, 170, 28);
        lblPagoInicial.setText("$ 0.0");
        lblPagoInicial.setFont(new java.awt.Font("Dialog", 1, 16));
        lblPagoInicial.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlPagos.add(lblPagoInicial);
        lblPagoInicial.setBounds(36, 63, 170, 28);
        lblTotalFin.setText("$ 0.0");
        lblTotalFin.setFont(new java.awt.Font("Dialog", 1, 16));
        lblTotalFin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlPagos.add(lblTotalFin);
        lblTotalFin.setBounds(240, 63, 170, 28);
        lblPagoMensual.setText("$ 0.0");
        lblPagoMensual.setFont(new java.awt.Font("Dialog", 1, 16));
        lblPagoMensual.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlPagos.add(lblPagoMensual);
        lblPagoMensual.setBounds(460, 63, 170, 28);
        lblMisCotizaciones.setText("Mis Cotizaciones");
        lblMisCotizaciones.setFont(new java.awt.Font("Dialog", 1, 16));
        getContentPane().add(lblMisCotizaciones);
        lblMisCotizaciones.setBounds(295, 365, 180, 25);
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Activas", "No Activas"}));
        cmbStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbStatusActionPerformed(evt);
            }
        });
        getContentPane().add(cmbStatus);
        cmbStatus.setBounds(500, 365, 180, 27);
        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(36, 402, 685, 150);
        jScrollPane1.setViewportView(tbDatos);
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(75, 586, 130, 39);
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCancelar);
        btnCancelar.setBounds(265, 586, 130, 39);
        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCerrar);
        btnCerrar.setBounds(450, 586, 130, 39);
        pack();
    }//GEN-END:initComponents

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        this.limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        this.limpiar();
        this.deshabilitar();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        // TODO add your handling code here:
        if(JOptionPane.YES_OPTION == JOptionPane.showConfirmDialog(this,"Deseas salir",
                "Cotizacion",JOptionPane.YES_NO_OPTION)){
            this.dispose();
        }
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
        this.habilitar();
        this.txtNumCotizacion.requestFocus();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        Cotizacion resCotizacion; // buscar Cotizacion
        Cotizacion cotizacion; // llenar el objeto
        CotizacionDb db = new CotizacionDb();
        if(!this.txtNumCotizacion.getText().isBlank()){
            resCotizacion = (Cotizacion) db.buscar(this.txtNumCotizacion.getText());
            if(resCotizacion.getIdCotizacion()> 0 ){
                this.mostrarDatos(resCotizacion);
                if(resCotizacion.getStatus()==1){
                    this.deshabilitar();
                    this.btnHabilitar.setEnabled(true);
                }
                else {
                    this.habilitar();
                }
            } else this.mostrarMensaje("No se encontro , o suergio un error","Cotizacion");
        } else this.mostrarMensaje("Faltaro capturar numero ","corizacion");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnDeshabilitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeshabilitarActionPerformed
        // TODO add your handling code here:
        CotizacionDb db = new CotizacionDb();
        if(this.lblId.getText().isEmpty()) return;
        db.deshabilitar(Integer.parseInt(this.lblId.getText()));
        int status = this.cmbStatus.getSelectedIndex();
        this.llenarTabla(status);
        this.mostrarMensaje("Se deshabilito el registro", "Cotizacion");
        this.deshabilitar();
        this.limpiar();
    }//GEN-LAST:event_btnDeshabilitarActionPerformed

    private void btnHabilitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHabilitarActionPerformed
        // TODO add your handling code here:
        CotizacionDb db = new CotizacionDb();
        if(this.lblId.getText().isEmpty()) return;
        db.habilitar(Integer.parseInt(this.lblId.getText()));
        int status = this.cmbStatus.getSelectedIndex();
        this.llenarTabla(status);
        this.mostrarMensaje("Se habilito el registro", "Cotizacion");
        this.deshabilitar();
        this.limpiar();
    }//GEN-LAST:event_btnHabilitarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        Cotizacion resCotizacion; // buscar Cotizacion
        Cotizacion cotizacion; // llenar el objeto
        CotizacionDb db = new CotizacionDb();
        if(this.validar() == true){
            cotizacion = this.llenarObjeto();
            resCotizacion = (Cotizacion) db.buscar(this.txtNumCotizacion.getText());
            if(resCotizacion.getIdCotizacion()> 0 ){
                // se actualiza
                int id = db.actualizar(cotizacion);
                if(id>0) this.mostrarMensaje("Se actualizo con exito","Cotizacion ");
                else this.mostrarMensaje("No se encontro Id , o surgio un error al Actualizar", "Cotizacion");
            } else {
                int id = db.insertar(cotizacion);
                if(id>0) this.mostrarMensaje("Se Agrego  con exito","Cotizacion ");
                else this.mostrarMensaje("No se encontro Id , o surgio un error al Insertar", "Cotizacion");
            }
            this.llenarTabla(this.cmbStatus.getSelectedIndex());  // Se agrego para mostrar el dato insertado o modificado
            this.deshabilitar();
            this.limpiar();
        }
        else this.mostrarMensaje("Faltaron informacion", "cotizacion");
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void cmbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStatusActionPerformed
        // TODO add your handling code here:
        int x= this.cmbStatus.getSelectedIndex();
        this.llenarTabla(x);
    }//GEN-LAST:event_cmbStatusActionPerformed

    //GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel lblNumCotizacion;
    private javax.swing.JTextField txtNumCotizacion;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblFecha;
    private com.toedter.calendar.JDateChooser jdcFecha;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JLabel lblPorcentaje;
    private javax.swing.JSpinner spnPorcentaje;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JLabel lblPlazos;
    private javax.swing.JRadioButton rdb12;
    private javax.swing.JRadioButton rdb24;
    private javax.swing.JRadioButton rdb36;
    private javax.swing.JRadioButton rdb48;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnDeshabilitar;
    private javax.swing.JButton btnHabilitar;
    private javax.swing.JPanel pnlPagos;
    private javax.swing.JLabel lblTituloInicial;
    private javax.swing.JLabel lblTituloTotal;
    private javax.swing.JLabel lblTituloMensual;
    private javax.swing.JLabel lblPagoInicial;
    private javax.swing.JLabel lblTotalFin;
    private javax.swing.JLabel lblPagoMensual;
    private javax.swing.JLabel lblMisCotizaciones;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbDatos;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCerrar;
    //GEN-END:variables
}
