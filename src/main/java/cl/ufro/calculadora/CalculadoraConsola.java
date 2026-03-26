package cl.ufro.calculadora;

import java.util.Scanner;

public class CalculadoraConsola {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        mostrarBienvenida();
        double primerNumero = leerNumero(scanner, "Ingrese el primer numero: ");
        double segundoNumero = leerNumero(scanner, "Ingrese el segundo numero: ");
        String operacion = leerOperacion(scanner);
        double resultado = calcularResultado(primerNumero, segundoNumero, operacion);

        mostrarResultado(resultado);
    }

    private static void mostrarBienvenida() {
        System.out.println("Calculadora de consola");
        System.out.println("Seleccione una operacion basica entre dos numeros.");
    }

    private static double leerNumero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextDouble();
    }

    private static String leerOperacion(Scanner scanner) {
        System.out.print("Ingrese la operacion (+, -, *, /): ");
        return scanner.next();
    }

    private static double calcularResultado(double primerNumero, double segundoNumero, String operacion) {
        if (operacion.equals("+")) {
            return primerNumero + segundoNumero;
        }

        if (operacion.equals("-")) {
            return primerNumero - segundoNumero;
        }

        if (operacion.equals("*")) {
            return primerNumero * segundoNumero;
        }

        if (operacion.equals("/")) {
            return primerNumero / segundoNumero;
        }

        System.out.println("La operacion ingresada no es valida.");
        return 0;
    }

    private static void mostrarResultado(double resultado) {
        System.out.println("El resultado de la operacion es: " + resultado);
    }
}
