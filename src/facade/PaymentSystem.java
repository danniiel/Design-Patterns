package facade;

public class PaymentSystem {
    public boolean processPayment(String paymentMethod, double amount) {
        System.out.println("💳 [Pago] Procesando $" + amount + " con " + paymentMethod);
        return true;
    }
}
