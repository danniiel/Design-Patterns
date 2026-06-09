package strategy;

public class Main {
    public static void main(String[] args) {

        int[] numbers = {5, 2, 9, 1, 3,3,4,5,6,8,6};

        Ordenador ordenador = new Ordenador();

        ordenador.setOrderStrategy(new BubbleSort());
        ordenador.ejecutar(numbers.clone());

        ordenador.setOrderStrategy(new SelectionSort());
        ordenador.ejecutar(numbers.clone());

        ordenador.setOrderStrategy(new OrderingJava());
        ordenador.ejecutar(numbers.clone());

        ordenador.setOrderStrategy(new SmartSort());
        ordenador.ejecutar(numbers.clone());
    }
}
