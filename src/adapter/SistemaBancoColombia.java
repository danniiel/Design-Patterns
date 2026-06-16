package adapter;

public class SistemaBancoColombia {
    public void iniciarTransaccion(double valorEnPesos) {
        System.out.println("🏦 [BancoColombia] Iniciando transacción por $" + valorEnPesos + " COP");
    }
    public String consultarRespuestaBanco() {
        return "🏦 [BancoColombia] Transacción aprobada";
    }
}
