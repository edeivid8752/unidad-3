package com.mycompany.unidad3.examen;

public class Camion extends Vehiculo {
    private int toneladasCarga;
    private int numEjes;
    private Conductor conductor;
    
    public Camion(String serie, String marca, String modelo,
            int año, float precio, int toneladasCarga,
            int numEjes, Conductor conductor) {

        super(serie, marca, modelo, año, precio);
        this.toneladasCarga = toneladasCarga;
        this.numEjes = numEjes;
        this.conductor = conductor;
    }
    
    @Override
    public float pagarImpuestoAnual(int añoActual) {
        float pagoBase = precio * TASA_BASE;
        float impuesto;

        if (getAntiguedad(añoActual) <= 3) {
            impuesto = toneladasCarga * 500;
        } else {
            impuesto = pagoBase;
        }

        return impuesto;
    }
    
    public float calcularSueldoConductor() {
        return conductor.calcularSueldo() * 12;
    }

    public float calcularISRConductor() {
        return calcularSueldoConductor() * 0.16F;
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Toneladas de carga: " + toneladasCarga);
        System.out.println("Numero de ejes: " + numEjes);
        System.out.println("Numero de licencia: " + conductor.getNumLicencia());
        System.out.println("Nombre: " + conductor.getNombre());
        System.out.println("Domicilio: " + conductor.getDomicilio());
        System.out.println("Telefono: " + conductor.getTelefono());
        System.out.println("Tipo de conductor: " + conductor.getTipo());
        System.out.println("Sueldo mensual: " + conductor.calcularSueldo());
        System.out.println("Sueldo anual: " + calcularSueldoConductor());
        System.out.println("ISR anual: " + calcularISRConductor());
    }
}
