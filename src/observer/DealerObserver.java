package observer;

public class DealerObserver implements Observer{
    @Override
    public void actualizar(String numeroPedido, EstadoPedido estadoPedido) {
        if (estadoPedido == EstadoPedido.EN_CAMINO) {
            System.out.println("🛵 [REPARTIDOR] Recoger pedido #" + numeroPedido);
        }
    }
}
