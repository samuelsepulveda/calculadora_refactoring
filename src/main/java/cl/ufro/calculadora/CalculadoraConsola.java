package cl.ufro.calculadora;

import java.util.Scanner;

public class CalculadoraConsola {

    private static final String SUMA = "+";
    private static final String RESTA = "-";
    private static final String MULTIPLICACION = "*";
    private static final String DIVISION = "/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        mostrarBienvenida();
        double primerNumero = leerNumero(scanner, "Ingrese el primer numero: ");
        double segundoNumero = leerNumero(scanner, "Ingrese el segundo numero: ");
        String operacion = leerOperacion(scanner);

        if (esDivisionPorCero(operacion, segundoNumero)) {
            System.out.println("No es posible dividir por cero.");
            return;
        }

        double resultado = calcularResultado(primerNumero, segundoNumero, operacion);
        mostrarResultado(resultado);
    }

    private static void mostrarBienvenida() {
        System.out.println("Calculadora de consola");
        System.out.println("Seleccione una operacion basica entre dos numeros.");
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
        while (true) {
            System.out.print("Ingrese la operacion (+, -, *, /): ");
            String operacion = scanner.next().trim();

            if (esOperacionValida(operacion)) {
                return operacion;
            }

            System.out.println("La operacion ingresada no es valida.");
        }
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

        return 0;
    }

    private static boolean esOperacionValida(String operacion) {
        return operacion.equals(SUMA)
                || operacion.equals(RESTA)
                || operacion.equals(MULTIPLICACION)
                || operacion.equals(DIVISION);
    }

    private static boolean esDivisionPorCero(String operacion, double segundoNumero) {
        return operacion.equals(DIVISION) && segundoNumero == 0;
    }

    private static void mostrarResultado(double resultado) {
        System.out.println("El resultado de la operacion es: " + resultado);
    }
}
