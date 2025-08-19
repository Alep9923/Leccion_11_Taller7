package Taller7_JAVA;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seleccione una opción de calculadora:");
        System.out.println("1. Convertir kilogramos a libras");
        System.out.println("2. Convertir metros a centímetros");
        System.out.println("3. Convertir de Celsius a Fahrenheit");
        System.out.println("4. Calcular el promedio de 3 calificaciones");
        System.out.println("5. Ingresar a tu supercalculadora inteligente y avanzada");
        System.out.print("Ingrese el número de la opción deseada: ");

        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                Conversiones.convertirKgALibras(10);
                break;
            case 2:
                Conversiones.convertirMetrosACm(199);
                break;
            case 3:
                Conversiones.convertirCelsiusAFahrenheit(2);
                break;
            case 4:
                Calificaciones.sistemaCalificaciones();
                break;
            case 5:
                CalculadoraCientifica.iniciarCalculadora();
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }

        scanner.close();
    }
}
