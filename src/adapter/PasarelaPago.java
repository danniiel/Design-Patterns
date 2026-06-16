package adapter;

public interface PasarelaPago {
    boolean procesarPago(String moneda, double monto);
    String obtenerEstado();
}
