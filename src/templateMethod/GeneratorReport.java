package templateMethod;

public abstract class GeneratorReport {
    // Template Method — el esqueleto fijo
    public final void generate() {
        connect();
        extractData();
        processData();
        generateReport();
        closeConnection();
    }

    // Pasos FIJOS — iguales para todos
    private void connect() {
        System.out.println("🔌 Conectando a fuente de datos...");
    }
    private void closeConnection() {
        System.out.println("🔌 Cerrando conexión.\n");
    }

    // Pasos VARIABLES — cada subclase los implementa
    protected abstract void extractData();
    protected abstract void processData();
    protected abstract void generateReport();
}
