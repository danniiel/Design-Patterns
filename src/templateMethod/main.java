package templateMethod;

public class main {
    public static void main(String[] args) {
        GeneratorReport report = new ReporteVentas();
        GeneratorReport report1 = new InventoryReport();
        GeneratorReport report2 = new UserReport();

        report.generate();
        report1.generate();
        report2.generate();
    }
}
