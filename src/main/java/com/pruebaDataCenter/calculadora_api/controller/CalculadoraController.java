package com.pruebaDataCenter.calculadora_api.controller;

import com.pruebaDataCenter.calculadora_api.singleton.CalculadoraSingleton;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculadora")
public class CalculadoraController {
    @GetMapping("/{operacion}")
    public double calcular(
            @PathVariable String operacion,
            @RequestParam double a,
            @RequestParam double b) {

        return CalculadoraSingleton.getInstancia().operar(operacion, a, b);
    }
}
