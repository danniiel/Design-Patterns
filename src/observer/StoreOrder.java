package observer;

import java.util.ArrayList;
import java.util.List;

public class StoreOrder implements Subject{

    private String numeroPedido;
    private EstadoPedido estadoPedido;

    private List<Observer> observerList = new ArrayList<>();

    public StoreOrder(String numeroPedido, EstadoPedido estadoPedido) {
        this.numeroPedido = numeroPedido;
        this.estadoPedido = estadoPedido;
    }

    @Override
    public void suscribir(Observer observer) {
        observerList.add(observer);
        System.out.println("✅ Suscrito a alertas de: " + numeroPedido);
    }

    @Override
    public void desuscribir(Observer observer) {
        observerList.remove(observer);
        System.out.println("❌ Desuscrito de alertas de: " + numeroPedido);
    }

    @Override
    public void notificarObservers() {
        for (Observer o : observerList){
            o.actualizar(numeroPedido, estadoPedido);
        }
    }

    public void setEstado(EstadoPedido nuevoEstado) {
        System.out.println("\n📦 Pedido " + numeroPedido +
                                   " cambió a: " + nuevoEstado);
        this.estadoPedido = nuevoEstado;
        notificarObservers(); // notifica automáticamente al cambiar
    }
}
