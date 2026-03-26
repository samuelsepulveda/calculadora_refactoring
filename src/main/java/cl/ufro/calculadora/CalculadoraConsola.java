package cl.ufro.calculadora;

import java.util.Scanner;

public class CalculadoraConsola {

    private static final String SUMA = "+";
    private static final String RESTA = "-";
    private static final String MULTIPLICACION = "*";
    private static final String DIVISION = "/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            ejecutarCalculadora(scanner);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Error aritmetico: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ocurrio un error inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void mostrarBienvenida() {
        System.out.println("Calculadora de consola");
        System.out.println("Seleccione una operacion basica entre dos numeros.");
    }

    private static void ejecutarCalculadora(Scanner scanner) {
        mostrarBienvenida();
        double primerNumero = leerNumero(scanner, "Ingrese el primer numero: ");
        double segundoNumero = leerNumero(scanner, "Ingrese el segundo numero: ");
        String operacion = leerOperacion(scanner);

        validarOperacion(operacion);
        validarDivision(operacion, segundoNumero);

        double resultado = calcularResultado(primerNumero, segundoNumero, operacion);
        mostrarResultado(resultado);
    }

    private static double leerNumero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);

            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            }

            System.out.println("Debe ingresar un numero valido.");
            scanner.next();
        }
    }

    private static String leerOperacion(Scanner scanner) {
        System.out.print("Ingrese la operacion (+, -, *, /): ");
        return scanner.next().trim();
    }

    private static double calcularResultado(double primerNumero, double segundoNumero, String operacion) {
        if (operacion.equals(SUMA)) {
            return primerNumero + segundoNumero;
        }

        if (operacion.equals(RESTA)) {
            return primerNumero - segundoNumero;
        }

        if (operacion.equals(MULTIPLICACION)) {
            return primerNumero * segundoNumero;
        }

        if (operacion.equals(DIVISION)) {
            return primerNumero / segundoNumero;
        }

        throw new IllegalArgumentException("La operacion '" + operacion + "' no esta soportada.");
    }

    private static boolean esOperacionValida(String operacion) {
        return operacion.equals(SUMA)
                || operacion.equals(RESTA)
                || operacion.equals(MULTIPLICACION)
                || operacion.equals(DIVISION);
    }

    private static void validarOperacion(String operacion) {
        if (!esOperacionValida(operacion)) {
            throw new IllegalArgumentException("Debe ingresar una operacion valida.");
        }
    }

    private static void validarDivision(String operacion, double segundoNumero) {
        if (operacion.equals(DIVISION) && segundoNumero == 0) {
            throw new ArithmeticException("No es posible dividir por cero.");
        }
    }

    private static void mostrarResultado(double resultado) {
        System.out.println("El resultado de la operacion es: " + resultado);
    }
}
