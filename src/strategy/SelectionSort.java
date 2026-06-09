package strategy;

public class SelectionSort implements OrderStrategy {
    @Override
    public void order(int[] array) {
        int n = array.length;

        // Mueve el límite del arreglo ordenado uno por uno
        for (int i = 0; i < n - 1; i++) {
            // Encuentra el índice del elemento mínimo en el arreglo desordenado
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            // Intercambia el elemento mínimo encontrado con el primer elemento
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }

    @Override
    public String getNombre() {
        return "Selection sort";
    }
}
