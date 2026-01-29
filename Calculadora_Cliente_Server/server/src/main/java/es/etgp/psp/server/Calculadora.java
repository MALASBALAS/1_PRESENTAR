package es.etgp.psp.server;

import java.io.IOException;

public class Calculadora {

    public static String calcular(int num1, String operacion, int num2) throws IOException {
        String resultado;

        switch (operacion) {
            case "+":
                resultado = String.valueOf(num1 + num2);
                break;
            case "-":
                resultado = String.valueOf(num1 - num2);
                break;
            case "*","x":
                resultado = String.valueOf(num1 * num2);
                break;
            case "/":
                if (num2 != 0) {
                    resultado = String.valueOf(num1 / num2);
                } else {
                    resultado = "Error: División por cero";
                }
                break;
            default:
                resultado = "Error: Operación no válida";
                break;
        }
        
        return resultado;
    }
}