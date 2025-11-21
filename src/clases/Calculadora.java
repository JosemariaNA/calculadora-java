package clases;

public class Calculadora {
    private double num1 = 0;
    private double num2 = 0;
    private double resultado = 0;
    private String operador = "";
    private boolean nuevaOperacion = true;

    // Getter y Setter para controlar desde la interfaz
    public boolean isNuevaOperacion() {
        return nuevaOperacion;
    }

    public void setNuevaOperacion(boolean nuevaOperacion) {
        this.nuevaOperacion = nuevaOperacion;
    }

    public String getOperador() {
        return operador;
    }

    // Método para agregar números
    public String agregarNumero(String textoActual, String numero) {
        if (nuevaOperacion || textoActual.equals("0")) {
            nuevaOperacion = false;
            return numero;
        } else {
            return textoActual + numero;
        }
    }

    // Método para guardar el operador y el primer número
    public void operar(String texto, String operador) {
        this.num1 = Double.parseDouble(texto);
        this.operador = operador;
        this.nuevaOperacion = true;
    }

    // Método para calcular el resultado
    public String calcular(String textoActual) {
        this.num2 = Double.parseDouble(textoActual);

        switch (operador) {
            case "+":
                resultado = num1 + num2;
                break;
            case "-":
                resultado = num1 - num2;
                break;
            case "X":
                resultado = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    return "Error";
                }
                resultado = num1 / num2;
                break;
        }

        this.nuevaOperacion = true;
        return String.valueOf(resultado);
    }

    // Método para limpiar todo
    public String limpiar() {
        num1 = num2 = resultado = 0;
        operador = "";
        nuevaOperacion = true;
        return "0";
    }
}
