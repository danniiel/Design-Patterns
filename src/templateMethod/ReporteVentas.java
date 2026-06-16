package templateMethod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReporteVentas extends GeneratorReport {

    private List<Double> ventas = new ArrayList<>(); // se llena en extraerDatos()
    private int cantidad;
    private double sumaTotal;

    @Override
    protected void extractData() {
        // simula datos — en la vida real vendría de una BD
        ventas.addAll(Arrays.asList(150000.0, 320000.0, 89000.0, 410000.0));
        System.out.println("📊 [Ventas] " + ventas.size() + " registros extraídos");
    }

    @Override
    protected void processData() {
        cantidad = ventas.size();
        for (Double d: ventas){
            sumaTotal += d;
        }
        double promedio = sumaTotal / cantidad;
        System.out.println("📊 Total ventas: " + cantidad);
        System.out.printf("📊 Suma total  : $%.2f%n", sumaTotal);
        System.out.printf("📊 Promedio    : $%.2f%n", promedio);
    }

    @Override
    protected void generateReport() {
        System.out.println("📊 [Ventas] ");
        for (Double d: ventas){
            System.out.println(" | " + d + " | " );
        }
    }
}
