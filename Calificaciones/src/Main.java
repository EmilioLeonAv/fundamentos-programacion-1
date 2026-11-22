import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] calificaciones = capturarCalificaciones();
        mostrarCalificaciones(calificaciones);
        int aprobados = contarAprobados(calificaciones);
        int reprobados = contarReprobados(calificaciones);
        System.out.println("Alumnos aprobados: " + aprobados);
        System.out.println("Alumnos reprobados: " + reprobados);
    }

    public static int[] capturarCalificaciones() {
        Scanner teclado = new Scanner(System.in);
        int[] calificaciones = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Captura la calificación del alumno " + (i + 1) + ": ");
            int cal = teclado.nextInt();
            while (cal < 0 || cal > 100) {
                System.out.println("La calificación debe estar entre 0 y 100.");
                System.out.print("Captura la calificación del alumno " + (i + 1) + ": ");
                cal = teclado.nextInt();
            }
            calificaciones[i] = cal;
        }
        return calificaciones;
    }

    public static void mostrarCalificaciones(int[] calificaciones) {
        System.out.println();
        System.out.println("Calificaciones capturadas:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }
        System.out.println();
    }

    public static int contarAprobados(int[] calificaciones) {
        int aprobados = 0;
        for (int i = 0; i < 10; i++) {
            if (calificaciones[i] >= 70) {
                aprobados++;
            }
        }
        return aprobados;
    }

    public static int contarReprobados(int[] calificaciones) {
        int reprobados = 0;
        for (int i = 0; i < 10; i++) {
            if (calificaciones[i] < 70) {
                reprobados++;
            }
        }
        return reprobados;
    }
}
