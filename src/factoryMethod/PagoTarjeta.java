package factoryMethod;

public class PagoTarjeta implements MetodoPago{
    private static final double COMISION = 0.03; // 3%
    private String numTarjeta;

    public PagoTarjeta(String numTarjeta) {
        this.numTarjeta = numTarjeta;
    }

    @Override
    public void pagar(double monto) {
        double comision = monto * COMISION;
        double total = monto + comision;
        System.out.println("💳 Tarjeta " + numTarjeta);
        System.out.printf("   Monto: $%.2f | Comisión (3%%): $%.2f | Total: $%.2f%n",
                          monto, comision, total);
    }
}
