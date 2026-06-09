package singleton;

public class MainSingleton {
    public static void main(String[] args) {
        ConfiguracionApp config1 = ConfiguracionApp.getInstance();
        ConfiguracionApp config2 = ConfiguracionApp.getInstance();

        // Verificar que son la misma instancia
        System.out.println("¿Son el mismo objeto? " + (config1 == config2)); // true

        // Modificar desde config1
        config1.setIdioma("en");
        config1.setTema("oscuro");

        // Ver que config2 también refleja el cambio (porque es el mismo objeto)
        System.out.println(config2); // idioma=en, tema=oscuro

        // Resetear
        config1.resetConfig();
        System.out.println(config2); // idioma=es, tema=claro → volvió al default
    }
}
