package strategy;

public class BubbleSort implements OrderStrategy{

    @Override
    public void order(int[] array) {
        int n = array.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            // Los últimos 'i' elementos ya están en su lugar correcto
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Intercambiar arr[j] y arr[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            // Si no hubo intercambios en esta pasada, el arreglo ya está ordenado
            if (!swapped) {
                break;
            }
        }
    }

    @Override
    public String getNombre() {
        return "Bubble sort";
    }
}
