package com.mycompany.unidad3.examen;

public class Automovil extends Vehiculo {
    private int numPuertas;
    private String tipoCombustible;
    
    public Automovil(String serie, String marca, String modelo,
            int año, float precio, int numPuertas, String tipoCombustible) {

        super(serie, marca, modelo, año, precio);
        this.numPuertas = numPuertas;
        this.tipoCombustible = tipoCombustible;
    }
    
    @Override
    public float pagarImpuestoAnual(int añoActual) {
        float pagoBase = precio * TASA_BASE;
        float impuesto;

        if (getAntiguedad(añoActual) < 3) {
            impuesto = pagoBase * 0.10F;
        } else {
            impuesto = pagoBase * 0.02F;
        }

        return impuesto;
    }
    
    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Numero de puertas: " + numPuertas);
        System.out.println("Tipo de combustible: " + tipoCombustible);
    }
}
