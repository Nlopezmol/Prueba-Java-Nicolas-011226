package com.empresa.rrhh;

public class TrabajadorPlanta extends Trabajador {

    private double bono;

    public TrabajadorPlanta(String nombre, double salarioBase, double bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bono;
    }
}