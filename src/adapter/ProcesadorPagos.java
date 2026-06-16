package adapter;

public class ProcesadorPagos {

    private PasarelaPago pasarelaPago;

    public ProcesadorPagos(PasarelaPago pasarelaPago) {
        this.pasarelaPago = pasarelaPago;
    }

    public void ejecutarPago(String moneda, double monto) {
        boolean exito = pasarelaPago.procesarPago(moneda, monto);
        System.out.println(exito ? "✅ Pago exitoso" : "❌ Pago fallido");
        System.out.println("Estado: " + pasarelaPago.obtenerEstado());
    }
}
