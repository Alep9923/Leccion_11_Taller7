package Taller7_JAVA;

import java.util.Scanner;

public class CalculadoraCientifica {

    public static void iniciarCalculadora() {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        double num1, num2, resultado;

        do {
            // Menú principal
            System.out.println("\n=== CALCULADORA CIENTÍFICA ===");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Potencia");
            System.out.println("6. Porcentaje");
            System.out.println("7. Raíz cuadrada");
            System.out.println("8. Salir");
            System.out.println("===============================");
            System.out.print("Seleccione una opción (1-8): ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1: // Suma
                    System.out.print("Ingrese el primer número: ");
                    num1 = scanner.nextDouble();

                    System.out.print("Ingrese el segundo número: ");
                    num2 = scanner.nextDouble();

                    resultado = num1 + num2;
                    resultado = Math.round(resultado * 100.0) / 100.0;
                    System.out.println("Resultado: " + num1 + " + " + num2 + " = " + resultado);

                    break;

                case 2: // Resta
                    System.out.print("Ingrese el primer número: ");
                    num1 = scanner.nextDouble();

                    System.out.print("Ingrese el segundo número: ");
                    num2 = scanner.nextDouble();

                    resultado = num1 - num2;
                    resultado = Math.round(resultado * 100.0) / 100.0;
                    System.out.println("Resultado: " + num1 + " - " + num2 + " = " + resultado);

                    break;

                case 3: // Multiplicación
                    System.out.print("Ingrese el primer número: ");
                    num1 = scanner.nextDouble();

                    System.out.print("Ingrese el segundo número: ");
                    num2 = scanner.nextDouble();

                    resultado = num1 * num2;
                    resultado = Math.round(resultado * 100.0) / 100.0;
                    System.out.println("Resultado: " + num1 + " * " + num2 + " = " + resultado);

                    break;

                case 4: // División
                    System.out.print("Ingrese el dividendo: ");
                    num1 = scanner.nextDouble();

                    System.out.print("Ingrese el divisor: ");
                    num2 = scanner.nextDouble();

                    if (num2 == 0) {

                        System.out.println("Error: No se puede dividir entre cero.");

                    } else {

                        resultado = num1 / num2;
                        resultado = Math.round(resultado * 100.0) / 100.0;
                        System.out.println("Resultado: " + num1 + " / " + num2 + " = " + resultado);

                    }

                    break;

                case 5: // Potencia
                    System.out.print("Ingrese la base: ");
                    num1 = scanner.nextDouble();

                    System.out.print("Ingrese el exponente: ");
                    num2 = scanner.nextDouble();

                    resultado = Math.pow(num1, num2);
                    resultado = Math.round(resultado * 100.0) / 100.0;
                    System.out.println("Resultado: " + num1 + " ^ " + num2 + " = " + resultado);

                    break;

                case 6: // Porcentaje
                    System.out.print("Ingrese el número: ");
                    num1 = scanner.nextDouble();

                    System.out.print("Ingrese el porcentaje: ");
                    num2 = scanner.nextDouble();

                    resultado = num1 * (num2 / 100);
                    resultado = Math.round(resultado * 100.0) / 100.0;
                    System.out.println("Resultado: " + num2 + "% de " + num1 + " = " + resultado);

                    break;

                case 7: // Raíz cuadrada

                    System.out.print("Ingrese el número: ");

                    num1 = scanner.nextDouble();

                    if (num1 < 0) {

                        System.out.println("Error: No se puede calcular la raíz cuadrada de un número negativo.");

                    } else {

                        resultado = Math.sqrt(num1);
                        resultado = Math.round(resultado * 100.0) / 100.0;
                        System.out.println("Resultado: √" + num1 + " = " + resultado);

                    }

                    break;

                case 8: // Salir

                    System.out.println("Saliendo de la calculadora...");
                    break;

                default:
                    System.out.println("Opción no válida. Intente de nuevo.");

            }
        } while (opcion != 8);

        scanner.close();
    }

}
