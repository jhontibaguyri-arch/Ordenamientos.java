
import java.util.Random;

public class Ordemanientos {
    public static void main(String[] args) {
        int[] arrayOriginal = generarArrayAleatorio(100, 1, 100);

        int[] arrayBurbuja = arrayOriginal.clone();
        int[] arraySeleccion = arrayOriginal.clone();
        int[] arrayInsercion = arrayOriginal.clone();

        long inicio, fin;

        // Burbujacd C:\Users\HP\IdeaProjects\Semana4_Ordenamientosss
        inicio = System.nanoTime();
        burbuja(arrayBurbuja);
        fin = System.nanoTime();
        System.out.println("Tiempo de Burbuja: " + (fin - inicio) + " ns");

        // Selección
        inicio = System.nanoTime();
        seleccion(arraySeleccion);
        fin = System.nanoTime();
        System.out.println("Tiempo de Selección: " + (fin - inicio) + " ns");

        // Inserción
        inicio = System.nanoTime();
        insercion(arrayInsercion);
        fin = System.nanoTime();
        System.out.println("Tiempo de Inserción: " + (fin - inicio) + " ns");
    }

    // Generador de array aleatorio
    public static int[] generarArrayAleatorio(int tamaño, int min, int max) {
        int[] array = new int[tamaño];
        Random rand = new Random();
        for (int i = 0; i < tamaño; i++) {
            array[i] = rand.nextInt(max - min + 1) + min;
        }
        return array;
    }

    // Ordenamiento Burbuja
    public static void burbuja(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Ordenamiento Selección
    public static void seleccion(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }

    // Ordenamiento Inserción
    public static void insercion(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
