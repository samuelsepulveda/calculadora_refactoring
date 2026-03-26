package cl.ufro.calculadora;

import java.util.Scanner;

public class CalculadoraConsola {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Calculadora basica");
        System.out.print("Ingrese el primer numero: ");
        double a = sc.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        double b = sc.nextDouble();

        System.out.print("Ingrese la operacion (+, -, *, /): ");
        String op = sc.next();

        double r = 0;

        if (op.equals("+")) {
            r = a + b;
        } else if (op.equals("-")) {
            r = a - b;
        } else if (op.equals("*")) {
            r = a * b;
        } else if (op.equals("/")) {
            r = a / b;
        } else {
            System.out.println("Operacion no valida");
            return;
        }

        System.out.println("Resultado: " + r);
    }
}
