package com.proyectodb;

import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.lang.reflect.Field;
import java.sql.ResultSet;
import java.util.Date;
import javax.swing.*;

public final class PruebaBotones {
    private static final CotizacionDb db = new CotizacionDb();
    private static final String NUM = "P" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 12);

    public static void main(String[] args) throws Exception {
        if (!db.abrir()) throw new IllegalStateException("Se necesita MySQL con base_de_datos.sql ejecutado.");
        db.cerrar();
        try {
            SwingUtilities.invokeAndWait(PruebaBotones::probar);
        } finally {
            Cotizacion c = (Cotizacion) db.buscar(NUM);
            if (c != null) db.borrar(c.getIdCotizacion());
        }
        System.out.println("OK: todos los botones, filtros y operaciones probados.");
    }

    private static void probar() {
        JdiCotizacion v = new JdiCotizacion();
        try {
            v.setVisible(true);
            JTextField num = campo(v, "txtNumCotizacion", JTextField.class);
            JTextField desc = campo(v, "txtDescripcion", JTextField.class);
            JTextField precio = campo(v, "txtPrecio", JTextField.class);
            JSpinner porcentaje = campo(v, "spnPorcentaje", JSpinner.class);
            JComboBox<?> filtro = campo(v, "cmbStatus", JComboBox.class);
            JTable tabla = campo(v, "tbDatos", JTable.class);
            check(!num.isEnabled(), "Inicio: formulario bloqueado");

            pulsar(v, "btnNuevo");
            check(num.isEnabled(), "Nuevo");
            num.setText(NUM);
            pulsar(v, "btnLimpiar");
            check(num.getText().isEmpty() && num.isEnabled(), "Limpiar");
            pulsar(v, "btnCancelar");
            check(!num.isEnabled() && num.getText().isEmpty(), "Cancelar");

            pulsar(v, "btnNuevo");
            num.setText(NUM); desc.setText("Prueba de integración"); precio.setText("12000");
            porcentaje.setValue(20.0);
            campo(v, "jdcFecha", JDateChooser.class).setDate(new Date());
            modal(v, "btnGuardar", null, JOptionPane.OK_OPTION, "guardada correctamente");
            Cotizacion c = buscar();
            check(c.getStatus() == 0 && c.getPrecio() == 12000f, "Guardar: alta");
            check(Math.abs(c.calcularPagoMensual() - 800f) < 0.01f, "Cálculos");
            check(fila(tabla, c.getIdCotizacion()) >= 0, "Alta visible en tabla");
            check(existeEnConsulta(0, c.getIdCotizacion()), "mostrarTabla activos");

            modal(v, "btnBuscar", NUM, JOptionPane.OK_OPTION, "Número de cotización");
            check(NUM.equals(num.getText()) && num.isEnabled(), "Buscar");
            desc.setText("Prueba modificada"); precio.setText("15000");
            modal(v, "btnGuardar", null, JOptionPane.OK_OPTION, "guardada correctamente");
            Cotizacion mod = buscar();
            check(mod.getIdCotizacion() == c.getIdCotizacion() && mod.getPrecio() == 15000f
                && "Prueba modificada".equals(mod.getDescripcion()), "Guardar: modificación");
            int row = fila(tabla, mod.getIdCotizacion());
            check(row >= 0, "Modificación visible");
            check("Prueba modificada".equals(tabla.getValueAt(row, 2)), "Tabla actualizada");

            tabla.setRowSelectionInterval(row, row);
            pulsar(v, "btnDeshabilitar");
            check(buscar().getStatus() == 1 && fila(tabla, mod.getIdCotizacion()) == -1, "Deshabilitar");
            filtro.setSelectedIndex(1);
            row = fila(tabla, mod.getIdCotizacion());
            check(row >= 0 && existeEnConsulta(1, mod.getIdCotizacion()), "Filtro inactivos");
            tabla.setRowSelectionInterval(row, row);
            pulsar(v, "btnHabilitar");
            check(buscar().getStatus() == 0 && fila(tabla, mod.getIdCotizacion()) == -1, "Habilitar");
            filtro.setSelectedIndex(0);
            check(fila(tabla, mod.getIdCotizacion()) >= 0 && existeEnConsulta(0, mod.getIdCotizacion()), "Filtro activos");

            modal(v, "btnCerrar", null, JOptionPane.NO_OPTION, "¿Deseas salir?");
            check(v.isDisplayable(), "Cerrar: no");
            modal(v, "btnCerrar", null, JOptionPane.YES_OPTION, "¿Deseas salir?");
            check(!v.isDisplayable(), "Cerrar: sí");
        } finally { v.dispose(); }
    }

    private static Cotizacion buscar() {
        Cotizacion c = (Cotizacion) db.buscar(NUM);
        check(c != null, "Registro de prueba encontrado");
        return c;
    }
    private static boolean existeEnConsulta(int estado, int id) {
        try (ResultSet rs = db.mostrarTabla(estado)) {
            while (rs.next()) if (rs.getInt("idCotizacion") == id) return true;
            return false;
        } catch (Exception ex) { throw new AssertionError(ex); }
    }
    private static int fila(JTable t, int id) {
        for (int i = 0; i < t.getRowCount(); i++)
            if (((Number) t.getValueAt(i, 0)).intValue() == id) return i;
        return -1;
    }
    private static <T> T campo(JdiCotizacion v, String nombre, Class<T> tipo) {
        try {
            Field f = JdiCotizacion.class.getDeclaredField(nombre);
            f.setAccessible(true);
            return tipo.cast(f.get(v));
        } catch (ReflectiveOperationException ex) { throw new AssertionError(ex); }
    }
    private static void pulsar(JdiCotizacion v, String nombre) {
        JButton b = campo(v, nombre, JButton.class);
        check(b.isEnabled(), nombre + " disponible");
        b.doClick(0);
    }
    private static JOptionPane encontrar(Component c) {
        if (c instanceof JOptionPane p) return p;
        if (c instanceof Container cont)
            for (Component hijo : cont.getComponents()) {
                JOptionPane p = encontrar(hijo);
                if (p != null) return p;
            }
        return null;
    }
    private static void modal(JdiCotizacion v, String boton, String entrada, int opcion, String esperado) {
        String[] visto = {null};
        Timer timer = new Timer(25, e -> {
            for (Window w : Window.getWindows()) {
                if (!(w instanceof JDialog d) || d == v || !d.isShowing()) continue;
                JOptionPane p = encontrar(d);
                if (p == null) continue;
                visto[0] = String.valueOf(p.getMessage());
                if (entrada != null) p.setInputValue(entrada);
                p.setValue(opcion);
                return;
            }
        });
        timer.start();
        try { pulsar(v, boton); }
        finally { timer.stop(); }
        check(visto[0] != null && visto[0].contains(esperado), boton + ": diálogo " + visto[0]);
    }
    private static void check(boolean ok, String mensaje) {
        if (!ok) throw new AssertionError(mensaje);
        System.out.println("OK: " + mensaje);
    }
}
