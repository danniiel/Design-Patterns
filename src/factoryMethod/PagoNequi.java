package factoryMethod;

public class PagoNequi implements MetodoPago{

    private String cuentaNequi;

    public PagoNequi(String cuentaNequi) {
        this.cuentaNequi = cuentaNequi;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Cuenta nequi : " + cuentaNequi + " Monto: "+ monto);
    }
}
