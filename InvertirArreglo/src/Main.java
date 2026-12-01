public class Main {

    public static void main(String[] args) {
        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};
        System.out.print("Arreglo original: ");
        mostrar(numeros);
        invertir(numeros);
        System.out.print("Arreglo invertido: ");
        mostrar(numeros);
        int pos20 = buscar(numeros, 20);
        System.out.println("El 20 quedó en la posición " + pos20);
        int pos99 = buscar(numeros, 99);
        System.out.println("El 99 no está en el arreglo (" + pos99 + ")");
    }

    public static void mostrar(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
    public static void invertir(int[] arreglo) {
        int izquierda = 0;
        int derecha = arreglo.length - 1;
        while (izquierda < derecha) {
            int temp = arreglo[izquierda];
            arreglo[izquierda] = arreglo[derecha];
            arreglo[derecha] = temp;
            izquierda++;
            derecha--;
        }
    }
    public static int buscar(int[] arreglo, int numero) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == numero) {
                return i + 1;
            }
        }
        return -1;
    }
}