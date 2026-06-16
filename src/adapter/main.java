package adapter;

public class main {
    public static void main(String[] args) {
        System.out.println("===== PAGO CON BANCOLOMBIA =====");
        // 1. Creas el sistema externo
        SistemaBancoColombia bancoColombia = new SistemaBancoColombia();
        // 2. Lo envuelves en su Adapter
        PasarelaPago adapterBanco = new BancolombiaAdapter(bancoColombia);
        // 3. Se lo pasas al procesador — él no sabe qué hay adentro
        ProcesadorPagos procesador1 = new ProcesadorPagos(adapterBanco);
        procesador1.ejecutarPago("COP", 150000);

        System.out.println();

        System.out.println("===== PAGO CON PAYPAL =====");
        // Mismo proceso, diferente sistema externo
        PayPalSDK payPal = new PayPalSDK();
        PasarelaPago adapterPayPal = new PayPalAdapter(payPal);
        ProcesadorPagos procesador2 = new ProcesadorPagos(adapterPayPal);
        procesador2.ejecutarPago("COP", 150000); // ← misma moneda, el adapter convierte

        System.out.println();

        System.out.println("===== MONEDA NO SOPORTADA =====");
        procesador2.ejecutarPago("USD", 50); // ← retorna false porque solo acepta COP
    }
}
