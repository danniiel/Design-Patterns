package adapter;

public class BancolombiaAdapter implements PasarelaPago{

    public static final String COP = "COP";
    private SistemaBancoColombia sistemaBancoColombia;

    public BancolombiaAdapter(SistemaBancoColombia sistemaBancoColombia) {
        this.sistemaBancoColombia = sistemaBancoColombia;
    }

    @Override
    public boolean procesarPago(String moneda, double monto) {

        if (COP.equalsIgnoreCase(moneda)){
            sistemaBancoColombia.iniciarTransaccion(monto);
            return true;
        }
        return false;
    }

    @Override
    public String obtenerEstado() {
        return sistemaBancoColombia.consultarRespuestaBanco();
    }
}
