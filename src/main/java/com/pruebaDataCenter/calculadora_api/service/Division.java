package com.pruebaDataCenter.calculadora_api.service;

public class Division implements Operacion{
    @Override
    public double ejecutar(double a, double b) {
        if (b == 0) throw new ArithmeticException("No se puede dividir entre 0");
        return a / b;
    }
}
