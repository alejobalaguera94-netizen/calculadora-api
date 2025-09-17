package com.pruebaDataCenter.calculadora_api.service;

public class Multiplicacion implements Operacion {
    @Override
    public double ejecutar(double a, double b) {
        return a * b;
    }
}
