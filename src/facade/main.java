package facade;

public class main {
    public static void main(String[] args) {
        StoreFacade store = new StoreFacade();
        store.placeOrder("iPhone 15", 1, "Nequi", 4500000,
                          "Calle 10 #45-20, Medellín", "daniel@gmail.com");
    }
}
