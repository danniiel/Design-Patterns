package adapter;

public class PayPalAdapter implements PasarelaPago{

    public static final String COP = "COP";
    private PayPalSDK payPalSDK;

    public PayPalAdapter(PayPalSDK payPalSDK) {
        this.payPalSDK = payPalSDK;
    }

    @Override
    public boolean procesarPago(String moneda, double monto) {
        if (COP.equalsIgnoreCase(moneda)){
            var result = monto/4200;
            payPalSDK.makePayment(result);
            return true;
        }
        return false;
    }

    @Override
    public String obtenerEstado() {
        return Boolean.toString(payPalSDK.wasSuccessful());
    }
}
