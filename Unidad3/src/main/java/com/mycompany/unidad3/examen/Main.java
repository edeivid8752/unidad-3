package com.mycompany.unidad3.examen;

public class Main {

    public static void main(String[] args) {
        int añoActual = 2025;

        Automovil auto = new Automovil("AUTO123", "Toyota",
                "Corolla", 2024, 350000, 4, "Gasolina");

        Conductor conductor = new Conductor("LIC789", "Juan Pérez",
                "Calle Ficticia 123, CDMX", "55-1234-5678", 2);

        Camion camion = new Camion("CAM456", "Volvo",
                "FH16", 2022, 950000, 12, 2, conductor);

        System.out.println("Automovil");
        auto.imprimir();
        System.out.println("Impuesto anual: "
                + auto.pagarImpuestoAnual(añoActual));

        System.out.println();

        System.out.println("Camion con conductor");
        camion.imprimir();
        System.out.println("Impuesto anual: "
                + camion.pagarImpuestoAnual(añoActual));
    }
    
}
