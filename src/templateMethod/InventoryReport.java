package templateMethod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InventoryReport extends GeneratorReport {

    private List<Product> products = new ArrayList<>();
    private List<String> productStockLow = new ArrayList<>();

    @Override
    protected void extractData() {
        products.addAll(Arrays.asList(new Product("PC Laptop", 5), new Product("i phone", 3)));
        System.out.println("📊 [Productos] " + products.size() + " registros extraídos");
    }

    @Override
    protected void processData() {
        for (Product p: products){
            if (p.getAmount() <= 3){
                productStockLow.add(p.getName());
            }
        }

        System.out.println("📊 [Productos con stock bajo] " + productStockLow.size());
    }

    @Override
    protected void generateReport() {
        System.out.println("📊 [Producto criticos con stock bajo] ");
        for (String s: productStockLow){
            System.out.println("[Nombre producto ]" + s);
        }
    }
}
