package com.proyectodb;

import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class CotizacionDb implements dbMetodos {
    private String MYSQLDRIVE;
    private String SQLURLDB;
    private Connection conexion;
    private PreparedStatement sqlConsulta;
    private ResultSet registro;
    private String consulta;

    // constructor
    public CotizacionDb(){
        this.MYSQLDRIVE = "com.mysql.jdbc.Driver";
        this.SQLURLDB = "jdbc:mysql://localhost:3306/sistemas?user=root&password=contraseña de su base de datos";
    }

    public void mostrarTabla(ResultSet r,javax.swing.JTable tabla){
        DefaultTableModel modelo = new DefaultTableModel();
        try {
            ResultSetMetaData meta = r.getMetaData();
            int columnas = meta.getColumnCount();
            for(int i=1; i<=columnas; i++) {
                System.out.println(i + ":" + meta.getColumnName(i));
                modelo.addColumn(meta.getColumnName(i));
            }
            // agrgegar registros
            while(r.next()){
                Object [] fila = new Object[columnas];
                for(int i=0;i<=columnas-1;i++){
                    System.out.println("valor" + r.getObject(i+1));
                    fila[i] = r.getObject(i+1);
                }
                modelo.addRow(fila);
            }
            //asignar tabla
            tabla.setModel(modelo);
        }catch(SQLException e){
            System.err.println("Surgio error al meter en la tabla " + e.getMessage());
        }
    }

    // implementar los metodos de la interface de dbMetodos
    @Override
    public boolean abrir() {
        boolean exito = false;
        try {
            // abrir la base de datos
            this.conexion = DriverManager.getConnection(SQLURLDB);
            exito = true;
        } catch(SQLException e){
            exito = false;
        }
        return exito;
    }

    @Override
    public boolean cerrar() {
        boolean exito = false;
        try {
            if(!conexion.isClosed()){
                conexion.close();
                exito = true;
            }
        } catch(SQLException e){ exito = false; }
        return exito;
    }

    @Override
    public int insertar(Object obj) {
        Cotizacion cot = (Cotizacion) obj;
        int id=0;
        try {
            this.abrir();
            this.consulta = "INSERT INTO Cotizacion(numCotizacion,descripcion,"
                    + "precio,porcentaje,plazos,fecha,status) "
                    + "value(?,?,?,?,?,?,?)";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            // agregar valores a la consulta
            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            // nota la fecha debe de ser del paquete java.sql.Date
            this.sqlConsulta.setInt(7, cot.getStatus());
            id = this.sqlConsulta.executeUpdate();
        } catch(SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            id=-1;
        }
        return id;
    }

    @Override
    public int actualizar(Object obj) {
        Cotizacion cot = (Cotizacion) obj;
        int id=0;
        try {
            this.abrir();
            this.consulta = "update Cotizacion set numCotizacion = ?, descripcion = ?,"
                    + "precio = ?, porcentaje = ?, plazos = ?, "
                    + "fecha = ?, status = ? where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            // agregar valores a la consulta
            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            // nota la fecha debe de ser del paquete java.sql.Date
            this.sqlConsulta.setInt(7, cot.getStatus());
            this.sqlConsulta.setInt(8, cot.getIdCotizacion());
            id = this.sqlConsulta.executeUpdate();
        } catch(SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            id=-1;
        }
        System.err.println("I " + id);
        return id;
    }

    @Override
    public int habilitar(int id) {
        int idres=0;
        try {
            this.abrir();
            this.consulta = "update Cotizacion set status = ? where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 0);
            this.sqlConsulta.setInt(2, id);
            idres=this.sqlConsulta.executeUpdate();
            this.cerrar();
        } catch(SQLException e){
            System.err.println("Surgio un error " + e.getMessage());
            idres=-1;
        }
        return idres;
    }

    @Override
    public int deshabilitar(int id) {
        int idres=0;
        try {
            this.abrir();
            this.consulta = "update Cotizacion set status = ? where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 1);
            this.sqlConsulta.setInt(2, id);
            idres=this.sqlConsulta.executeUpdate();
            this.cerrar();
        } catch(SQLException e){
            System.err.println("Surgio un error " + e.getMessage());
            idres=-1;
        }
        return idres;
    }

    @Override
    public Object buscarId(int id){
        Cotizacion cot = new Cotizacion();
        try {
            if(!this.abrir()) return cot;
            this.consulta = "select * from Cotizacion where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1,id);
            this.registro = this.sqlConsulta.executeQuery();
            if(this.registro.next()){
                cot.setIdCotizacion(this.registro.getInt("idCotizacion"));
                cot.setNumCotizacion(this.registro.getString("numCotizacion"));
                cot.setDescripcion(this.registro.getString("descripcion"));
                cot.setPrecio(this.registro.getFloat("precio"));
                cot.setPorcentaje(this.registro.getFloat("porcentaje"));
                cot.setPlazos(this.registro.getInt("plazos"));
                cot.setFecha(this.registro.getDate("fecha"));
                cot.setStatus(this.registro.getInt("status"));
            }
        }catch(SQLException e){
            System.err.println("Surgio un error " + e.getMessage());
        }finally{this.cerrar();}
        return cot;
    }

    @Override
    public ResultSet buscarActivos(){
        try {
            if(!this.abrir()) return null;
            this.consulta = "select * from Cotizacion where status = 0";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.registro = this.sqlConsulta.executeQuery();
        }catch(SQLException e){
            System.err.println("Surgio un error " + e.getMessage());
            this.cerrar();
        }
        return this.registro;
    }

    @Override
    public ResultSet buscarNoActivos(){
        try {
            if(!this.abrir()) return null;
            this.consulta = "select * from Cotizacion where status = 1";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.registro = this.sqlConsulta.executeQuery();
        }catch(SQLException e){
            System.err.println("Surgio un error " + e.getMessage());
            this.cerrar();
        }
        return this.registro;
    }

    @Override
    public int borrar(int id){
        int idres=0;
        try {
            if(!this.abrir()) return -1;
            this.consulta = "delete from Cotizacion where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1,id);
            idres=this.sqlConsulta.executeUpdate();
        }catch(SQLException e){
            System.err.println("Surgio un error " + e.getMessage());
            idres=-1;
        }finally{this.cerrar();}
        return idres;
    }

    @Override
    public Object buscar(String num){
        Cotizacion cot = new Cotizacion();
        try {
            if(!this.abrir()) return cot;
            this.consulta = "select * from Cotizacion where numCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setString(1,num);
            this.registro = this.sqlConsulta.executeQuery();
            if(this.registro.next()){
                cot.setIdCotizacion(this.registro.getInt("idCotizacion"));
                cot.setNumCotizacion(this.registro.getString("numCotizacion"));
                cot.setDescripcion(this.registro.getString("descripcion"));
                cot.setPrecio(this.registro.getFloat("precio"));
                cot.setPorcentaje(this.registro.getFloat("porcentaje"));
                cot.setPlazos(this.registro.getInt("plazos"));
                cot.setFecha(this.registro.getDate("fecha"));
                cot.setStatus(this.registro.getInt("status"));
            }
        }catch(SQLException e){
            System.err.println("Surgio un error " + e.getMessage());
        }finally{this.cerrar();}
        return cot;
    }
}
