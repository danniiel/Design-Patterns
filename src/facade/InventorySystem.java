package facade;

public class InventorySystem {
    public boolean checkStock(String product, int amount) {
        System.out.println("📦 [Inventario] Verificando stock de " + product);
        return true; // simula que hay stock
    }
    public void reserveProduct(String product, int amount) {
        System.out.println("📦 [Inventario] Reservando " + amount + "x " + product);
    }
}
