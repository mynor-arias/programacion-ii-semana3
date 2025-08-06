import java.util.Scanner;

public class Main {

    // funcion para sacar promedio
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    // funcion para ver si aprobo o reprobo
    public static String obtenerEstado(double promedio) {
        if (promedio >= 61) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // arreglos para guardar hasta 5 estudiantes
        String[] nombres = new String[5];
        double[] promedios = new double[5];
        String[] estados = new String[5];

        // pedir cantidad de estudiantes
        System.out.print("Cuantos estudiantes vas a ingresar? (maximo 5): ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // limpiar salto

        if (cantidad > 5) {
            System.out.println("Solo se pueden maximo 5 estudiantes.");
            return;
        }

        // ingresar los datos
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nEstudiante #" + (i + 1));

            System.out.print("Nombre: ");
            nombres[i] = scanner.nextLine();

            System.out.print("Nota 1: ");
            double nota1 = scanner.nextDouble();

            System.out.print("Nota 2: ");
            double nota2 = scanner.nextDouble();

            System.out.print("Nota 3: ");
            double nota3 = scanner.nextDouble();
            scanner.nextLine(); // limpiar salto

            double promedio = calcularPromedio(nota1, nota2, nota3);
            promedios[i] = promedio;

            String estado = obtenerEstado(promedio);
            estados[i] = estado;
        }

        // mostrar resumen
        System.out.println("\nResumen de estudiantes:");
        System.out.println("------------------------");
        for (int i = 0; i < cantidad; i++) {
            System.out.println("Nombre: " + nombres[i] + "  Promedio: " + promedios[i] + "  Estado: " + estados[i]);
        }

        scanner.close();
    }
}
