package factoryMethod;

public class PagoPayPal implements MetodoPago{
    private static final double COMISION = 0.025;
    private String cuentaPayPal;

    public PagoPayPal(String cuentaPayPal) {
        this.cuentaPayPal = cuentaPayPal;
    }

    @Override
    public void pagar(double monto) {
        double comision = monto * COMISION;
        double total = monto + comision;
        System.out.println("💳 PayPal " + cuentaPayPal);
        System.out.printf("   Monto: $%.2f | Comisión (2.5%%): $%.2f | Total: $%.2f%n",
                          monto, comision, total);
    }
}
