package builder;

public class Main {
    public static void main(String[] args) {
        // PC gamer completa
        Computer gamer = new Computer.Builder()
                .procesador("Intel i9")
                .ram(32)
                .almacenamiento("1TB NVMe")
                .gpu("RTX 4070")
                .so("Windows 11")
                .precio(8500000)
                .build();

        // PC básica (solo obligatorios)
        Computer basica = new Computer.Builder()
                .procesador("Intel i3")
                .ram(8)
                .build();

        System.out.println(gamer);
        System.out.println();
        System.out.println(basica);
    }
}
