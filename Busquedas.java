import java.util.Arrays;
import java.util.Random;

public class Busquedas {

    // =====================
    // Búsqueda Lineal
    // =====================
    public static int busquedaLineal(int[] arr, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arr.length; i++) {
            comparaciones++;
            if (arr[i] == valor) {
                System.out.println("Lineal -> Comparaciones: " + comparaciones);
                return i; // encontrado
            }
        }
        System.out.println("Lineal -> Comparaciones: " + comparaciones);
        return -1; // no encontrado
    }

    // =====================
    // Búsqueda Binaria
    // =====================
    public static int busquedaBinaria(int[] arr, int valor) {
        int comparaciones = 0;
        int inicio = 0, fin = arr.length - 1;

        while (inicio <= fin) {
            comparaciones++;
            int medio = (inicio + fin) / 2;

            if (arr[medio] == valor) {
                System.out.println("Binaria -> Comparaciones: " + comparaciones);
                return medio; // encontrado
            } else if (arr[medio] < valor) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        System.out.println("Binaria -> Comparaciones: " + comparaciones);
        return -1; // no encontrado
    }

    // =====================
    // Programa Principal
    // =====================
    public static void main(String[] args) {
        Random rand = new Random();
        int[] arr = new int[20];

        // Generar números aleatorios entre 1 y 50
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(50) + 1;
        }

        // Mostrar arreglo original
        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(arr));

        // Escoger valores de prueba
        int valorExistente = arr[5];   // Un número que sí está
        int valorNoExistente = 999;    // Un número que no está

        // =====================
        // Pruebas de búsqueda
        // =====================
        System.out.println("\n=== Probando valor EXISTENTE (" + valorExistente + ") ===");
        busquedaLineal(arr, valorExistente);

        Arrays.sort(arr); // Ordenar antes de usar binaria
        System.out.println("Arreglo ordenado:");
        System.out.println(Arrays.toString(arr));
        busquedaBinaria(arr, valorExistente);

        System.out.println("\n=== Probando valor NO EXISTENTE (" + valorNoExistente + ") ===");
        busquedaLineal(arr, valorNoExistente);
        busquedaBinaria(arr, valorNoExistente);
    }
}
