package strategy;

import java.util.Arrays;

public class OrderingJava implements OrderStrategy{
    @Override
    public void order(int[] array) {
        Arrays.sort(array);
    }

    @Override
    public String getNombre() {
        return "Java sort";
    }
}
