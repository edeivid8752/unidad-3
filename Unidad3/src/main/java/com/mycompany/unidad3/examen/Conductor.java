package com.mycompany.unidad3.examen;

public class Conductor {
    private String numLicencia;
    private String nombre;
    private String domicilio;
    private String telefono;
    private int tipo;
    
    public Conductor(String numLicencia, String nombre,
            String domicilio, String telefono, int tipo) {

        this.numLicencia = numLicencia;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
        this.tipo = tipo;
    }
    
    public String getNumLicencia() {
        return numLicencia;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public String getTelefono() {
        return telefono;
    }

    public int getTipo() {
        return tipo;
    }

    public float calcularSueldo() {
        float sueldo = 0;

        if (tipo == 1) {
            sueldo = 15000;
        } else if (tipo == 2) {
            sueldo = 25000;
        } else if (tipo == 3) {
            sueldo = 32000;
        }

        return sueldo;
    }
}
