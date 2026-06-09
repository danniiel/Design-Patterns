package factoryMethod;



public class PagosFactory {

    private static final double MONTO_MINIMO = 1000.0;

    public static MetodoPago pagos(TipoPago metodo, String numero) {
        return pagos(metodo, numero, 0);
    }

    public static MetodoPago pagos(TipoPago metodo, String numero, double monto) {
        if (monto > 0 && monto < MONTO_MINIMO) {
            throw new IllegalArgumentException(
                    "Monto mínimo de pago: $" + MONTO_MINIMO);
        }
        switch (metodo) {
            case TARJETA: return new PagoTarjeta(numero);
            case PAYPAL:  return new PagoPayPal(numero);
            case NEQUI:   return new PagoNequi(numero);
            default: throw new IllegalArgumentException("Tipo no soportado");
        }
    }
}
