package com.empresa.rrhh;

import java.util.List;

public class Nomina {

    public static double calcularTotal(List<Trabajador> trabajadores) {
        double total = 0;
        for (Trabajador t : trabajadores) {
            total += t.calcularSalario();
        }
        return total;
    }
}
