package com.empresa.rrhh;

public class TrabajadorContratista extends Trabajador {

    private int horas;
    private double valorHora;

    public TrabajadorContratista(String nombre, int horas, double valorHora) {
        super(nombre, 0);
        this.horas = horas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSalario() {
        return horas * valorHora;
    }
}