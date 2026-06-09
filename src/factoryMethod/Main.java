package factoryMethod;

public class Main {
    public static void main(String[] args) {
        MetodoPago m1 = PagosFactory.pagos(TipoPago.TARJETA, "1234789");
        MetodoPago m2 = PagosFactory.pagos(TipoPago.PAYPAL, "12ert");
        MetodoPago m3 = PagosFactory.pagos(TipoPago.NEQUI, "310234");

        m1.pagar(1000000);
        m2.pagar(2000000);
        m3.pagar(3000000);
    }
}
