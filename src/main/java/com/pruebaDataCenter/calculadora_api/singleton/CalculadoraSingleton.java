package com.pruebaDataCenter.calculadora_api.singleton;

import com.pruebaDataCenter.calculadora_api.service.Operacion;
import com.pruebaDataCenter.calculadora_api.service.OperacionFactory;

public class CalculadoraSingleton {

    private static CalculadoraSingleton instancia;

    private CalculadoraSingleton() {}

    public static CalculadoraSingleton getInstancia() {
        if (instancia == null) {
            instancia = new CalculadoraSingleton();
        }
        return instancia;
    }

    public double operar(String tipo, double a, double b) {
        Operacion operacion = OperacionFactory.getOperacion(tipo);
        return operacion.ejecutar(a, b);
    }
}
