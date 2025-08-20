package Vallegrande.edu.pe.controller;

import Vallegrande.edu.pe.model.Calculadora;

public class CalculadoraController {
    public double operar(double n1, double n2, String operador) {
        Calculadora calc = new Calculadora(n1, n2);
        switch (operador) {
            case "+": return calc.sumar();
            case "-": return calc.restar();
            case "*": return calc.multiplicar();
            case "/": return calc.dividir();
            case "√": return calc.raizCuadrada();
            case "^": return calc.potencia();
            case "%": return calc.modulo();
            default: throw new IllegalArgumentException("Operador inválido");
        }
    }
}

