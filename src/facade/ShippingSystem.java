package facade;

public class ShippingSystem {
    public String generateShipping(String product, String address) {
        String trackingId = "COL-" + (int)(Math.random() * 9000 + 1000);
        System.out.println("🚚 [Envío] Generando envío a " + address);
        return trackingId;
    }
}
