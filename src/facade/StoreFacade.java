package facade;

public class StoreFacade {
    // Los subsistemas viven DENTRO del Facade
    private InventorySystem inventory = new InventorySystem();
    private PaymentSystem pay = new PaymentSystem();
    private ShippingSystem shipment = new ShippingSystem();
    private SystemNotifications notifications = new SystemNotifications();


    public void placeOrder(String product, int amount,
                           String paymentMethod, double amountToPay,
                           String address, String email) {

        System.out.println("\n🛒 Iniciando pedido de " + amount + "x " + product);
        System.out.println("─────────────────────────────────────");

        // 1. Verificar y reservar stock
        boolean stock = inventory.checkStock(product, amount);
        if (!stock) {
            System.out.println("❌ [Pedido cancelado] Sin stock de: " + product);
            return;
        }
        inventory.reserveProduct(product, amount);

        // 2. Procesar pago
        boolean resultPago = pay.processPayment(paymentMethod, amountToPay);
        if (!resultPago) {
            System.out.println("❌ [Pedido cancelado] Pago rechazado con: " + paymentMethod);
            return;
        }

        // 3. Generar envío y capturar trackingId
        String trackingId = shipment.generateShipping(product, address);

        // 4. Notificar con el trackingId real
        notifications.sendConfirmation(email, trackingId);

        System.out.println("─────────────────────────────────────");
        System.out.println("✅ Pedido completado | Tracking: " + trackingId);
    }
}
