package observer;

public class KitchenObserver implements Observer{
    @Override
    public void actualizar(String numeroPedido, EstadoPedido estadoPedido) {
        if (estadoPedido == EstadoPedido.CONFIRMADO) {
            System.out.println("👨‍🍳 [COCINA] Nuevo pedido #" + numeroPedido + " — empezar a preparar");
        } else if (estadoPedido == EstadoPedido.PREPARANDO) {
            System.out.println("👨‍🍳 [COCINA] Pedido #" + numeroPedido + " en preparación");
        }
    }
}
