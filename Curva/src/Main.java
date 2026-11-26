public class Main {

    public static void mostrarArreglo(int[] calificaciones) {
        for (int i = 0; i < 10; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }
        System.out.println();
    }

    public static void aplicarCurva(int[] calificaciones) {
        for (int i = 0; i < 10; i++) {
            calificaciones[i] = calificaciones[i] + 5;
            if (calificaciones[i] > 100) {
                calificaciones[i] = 100;
            }
        }
    }

    public static int contarAprobados(int[] calificaciones) {
        int aprobados = 0;
        for (int i = 0; i < 10; i++) {
            if (calificaciones[i] >= 70) {
                aprobados = aprobados + 1;
            }
        }
        return aprobados;
    }

    public static void main(String[] args) {
        int[] calificaciones = {55, 68, 72, 90, 61, 98, 45, 77, 83, 59};

        mostrarArreglo(calificaciones);
        aplicarCurva(calificaciones);
        mostrarArreglo(calificaciones);
        System.out.println("\nAprobados: " + contarAprobados(calificaciones));
    }
}