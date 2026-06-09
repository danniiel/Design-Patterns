package observer;

public class AppClientObserver implements Observer{
    @Override
    public void actualizar(String numeroPedido, EstadoPedido estadoPedido) {
        if (estadoPedido == EstadoPedido.EN_CAMINO) {
            System.out.println("📱 [CLIENTE] Pedido #" + numeroPedido + " va en camino");
        } else if (estadoPedido == EstadoPedido.ENTREGADO) {
            System.out.println("📱 [CLIENTE] Pedido #" + numeroPedido + " fue entregado");
        }

    }
}
