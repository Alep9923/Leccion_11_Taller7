package Taller7_JAVA;
import java.util.Scanner;

public class Calificaciones {
    public static void sistemaCalificaciones () {
        Scanner scanner = new Scanner(System.in);

        var estudiante = new Estudiante();

        System.out.println("=== SISTEMA DE CALIFICACIONES (Java 17) ===");

        // Capturar datos del estudiante
        System.out.print("Nombre completo del estudiante: ");
        estudiante.nombre = scanner.nextLine();

        System.out.print("Usuario del estudiante: ");
        estudiante.usuario = scanner.nextLine();

        // Capturar calificaciones usando array
        double[] calificaciones = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Calificación " + (i + 1) + ": ");
            calificaciones[i] = scanner.nextDouble();
        }

        // Procesar calificaciones
        var resultado = procesarCalificaciones(calificaciones);

        // Generar reporte
        generarReporte(estudiante, calificaciones, resultado);

        scanner.close();
    }

    // Almacenar el resultado
    record ResultadoCalificaciones(double promedio, String letra, boolean aprobado) {}

    static class Estudiante {
        String nombre;
        String usuario;
    }

    private static ResultadoCalificaciones procesarCalificaciones(double[] calificaciones) {
        double suma = 0;
        for (double calificacion : calificaciones) {
            suma += calificacion;
        }
        double promedio = suma / calificaciones.length;

        String letra = determinarLetraCalificacion(promedio);
        boolean aprobado = promedio >= 70;

        return new ResultadoCalificaciones(promedio, letra, aprobado);
    }

    private static String determinarLetraCalificacion(double promedio) {
        return switch ((int) promedio / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> "F";
        };
    }

    private static void generarReporte(Estudiante estudiante, double[] calificaciones, ResultadoCalificaciones resultado) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("=== REPORTE DE ESTUDIANTE ===");
        System.out.println("=".repeat(40));

        System.out.println("Estudiante: " + estudiante.nombre.toUpperCase());
        System.out.println("Usuario: " + estudiante.usuario.toLowerCase());

        // Text Blocks
        System.out.println("""
            Calificaciones: %.1f, %.1f, %.1f
            Promedio: %.2f
            Calificación: %s
            Estado: %s
            """.formatted(
                calificaciones[0], calificaciones[1], calificaciones[2],
                resultado.promedio(),
                resultado.letra(),
                resultado.aprobado() ? "APROBADO" : "REPROBADO"
        ));

        // Información adicional
        String comentario = switch (resultado.letra()) {
            case "A" -> "¡Excelente trabajo! 🎓";
            case "B" -> "Buen desempeño 👍";
            case "C" -> "Aprobado, puede mejorar 💪";
            case "D" -> "Aprobado por poco ⚠️";
            case "F" -> "Necesita reforzamiento 📚";
            default -> "";
        };

        System.out.println("Comentario: " + comentario);
        System.out.println("=".repeat(40));
    }
}

