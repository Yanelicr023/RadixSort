import java.io.*;
import java.util.*;

public class RadixSort {

    // Función para obtener el valor máximo del arreglo
    static int getMax(int arr[]) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++)
            if (arr[i] > max)
                max = arr[i];
        return max;
    }

    // Conteo por dígito (Counting Sort)
    static void countingSort(int arr[], int exp) {
        int output[] = new int[arr.length];
        int count[] = new int[10];
        Arrays.fill(count, 0);

        // Contar ocurrencias
        for (int num : arr)
            count[(num / exp) % 10]++;

        // Calcular posiciones acumuladas
        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        // Llenar el arreglo de salida
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        // Copiar al arreglo original
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    // Radix Sort
    static void radixSort(int arr[]) {
        int max = getMax(arr);

        // Procesar cada dígito desde unidades, decenas...
        for (int exp = 1; max / exp > 0; exp *= 10)
            countingSort(arr, exp);
    }

    public static void main(String[] args) {
        try {
            // Leer archivo de entrada
            BufferedReader br = new BufferedReader(new FileReader("input.txt"));
            String linea = br.readLine();
            br.close();

            // Convertir la línea en números
            String[] partes = linea.split(" ");
            int arr[] = new int[partes.length];
            for (int i = 0; i < partes.length; i++)
                arr[i] = Integer.parseInt(partes[i]);

            // Ordenar
            radixSort(arr);

            // Guardar salida
            BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"));
            for (int num : arr)
                bw.write(num + " ");
            bw.close();

            System.out.println("Ordenamiento completado. Revisa output.txt");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}