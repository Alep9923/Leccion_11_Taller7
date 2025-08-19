package Taller7_JAVA;
import java.util.Scanner;

public class Conversiones {
    public static void convertirKgALibras(double scanner) {
        System.out.print("Ingresa kilogramos: ");
        double kg = scanner;
        double libras = kg * 2.20462;
        System.out.printf("%.2f kg = %.2f libras%n", kg, libras);
    }

    public static void convertirMetrosACm(double scanner) {
        System.out.print("Ingresa metros: ");
        double metros = scanner;
        double cm = metros * 100;
        System.out.printf("%.2f m = %.2f cm%n", metros, cm);
    }

    public static void convertirCelsiusAFahrenheit(double scanner) {
        System.out.print("Ingresa Celsius: ");
        double celsius = scanner;
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.printf("%.2f °C = %.2f °F%n", celsius, fahrenheit);
    }
}

