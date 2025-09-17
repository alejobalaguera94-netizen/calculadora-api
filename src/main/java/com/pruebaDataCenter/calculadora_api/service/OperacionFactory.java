package com.pruebaDataCenter.calculadora_api.service;

public class OperacionFactory {

    public static Operacion getOperacion(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "suma" -> new Suma();
            case "resta" -> new Resta();
            case "multiplicacion" -> new Multiplicacion();
            case "division" -> new Division();
            default -> throw new IllegalArgumentException("Operación no soportada: " + tipo);
        };
    }
}
