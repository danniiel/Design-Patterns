package observer;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        StoreOrder storeOrder = new StoreOrder("1234", EstadoPedido.CONFIRMADO);

        StatisticsObserver estadisticas = new StatisticsObserver();

        storeOrder.suscribir(new AppClientObserver());
        storeOrder.suscribir(new KitchenObserver());
        storeOrder.suscribir(new DealerObserver());
        storeOrder.suscribir(estadisticas); // ← se suscribe igual que los demás

        storeOrder.setEstado(EstadoPedido.CONFIRMADO);
        Thread.sleep(500);  // simula tiempo real entre estados

        storeOrder.setEstado(EstadoPedido.PREPARANDO);
        Thread.sleep(800);

        storeOrder.setEstado(EstadoPedido.EN_CAMINO);
        Thread.sleep(300);

        storeOrder.setEstado(EstadoPedido.ENTREGADO);

        // Al final, muestra el resumen de tiempos
        estadisticas.mostrarResumen("1234");
    }
}
