package com.mycompany.unidad3.examen;

public abstract  class Vehiculo implements ImpuestoAnual, Imprimible {
    protected String serie;
    protected String marca;
    protected String modelo;
    protected int año;
    protected float precio;
    
    public Vehiculo(String serie, String marca, String modelo, int año, float precio) {
        this.serie = serie;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.precio = precio;
    }
    
    public int getAntiguedad(int añoActual) {
        return añoActual - año;
    }
    
    @Override
    public void imprimir() {
        System.out.println("Serie: " + serie);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + año);
        System.out.println("Precio: " + precio);
    }
}
