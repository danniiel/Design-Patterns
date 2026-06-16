package adapter;

public class PayPalSDK {
    public void makePayment(double amountInDollars) {
        System.out.printf("💳 [PayPal] Processing payment of $%.2f USD%n", amountInDollars);
    }
    public boolean wasSuccessful() {
        return true;
    }
}
