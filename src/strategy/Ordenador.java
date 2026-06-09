package strategy;

import java.util.Arrays;

public class Ordenador {
    private OrderStrategy orderStrategy;

    public void setOrderStrategy(OrderStrategy orderStrategy) {
        this.orderStrategy = orderStrategy;
    }

    public void ejecutar(int[] array) {
        long inicio = System.nanoTime();         // ← antes
        orderStrategy.order(array);
        long fin = System.nanoTime();            // ← después

        System.out.println("Estrategia : " + orderStrategy.getNombre());
        System.out.println("Tiempo     : " + (fin - inicio) + " ns");
        System.out.println("Resultado  : " + Arrays.toString(array));
    }
}
