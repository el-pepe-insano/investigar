package com.calculadora.calculator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.calculadora.calculator.service.Calculadoraservice;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    @Autowired
    private Calculadoraservice calculadoraService;

    @GetMapping("/sum")
    public double sum(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.sum(a, b);
    }

    @GetMapping("/subtract")
    public double subtract(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.subtract(a, b);
    }

    @GetMapping("/multiply")
    public double multiply(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.multiply(a, b);
    }

    @GetMapping("/divide")
    public double divide(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.divide(a, b);
    }
}