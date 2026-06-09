package strategy;

public class SmartSort implements OrderStrategy {
    @Override
    public void order(int[] array) {
        OrderStrategy estrategia;

        if (array.length < 10) {
            estrategia = new BubbleSort();
        } else if (array.length < 1000) {
            estrategia = new SelectionSort();
        } else {
            estrategia = new OrderingJava(); // Arrays.sort usa TimSort, muy eficiente
        }

        System.out.println("  [SmartSort eligió: " + estrategia.getNombre() + "]");
        estrategia.order(array);
    }

    @Override
    public String getNombre() {
        return "Smart Sort";
    }
}
