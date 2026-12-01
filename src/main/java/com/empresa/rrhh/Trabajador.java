package com.empresa.rrhh;

public abstract class Trabajador {

    protected String nombre;
    protected double salarioBase;

    public Trabajador(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();
}