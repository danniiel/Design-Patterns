package singleton;

public class ConfiguracionApp {

    // 1. La única instancia (empieza en null)
    private static ConfiguracionApp instancia;

    // 2. Los "settings" de tu app (estos son tus atributos)
    private String idioma;
    private String tema;
    private String version;

    // 3. Constructor privado — aquí cargas los valores por defecto
    private ConfiguracionApp() {
        this.idioma  = "es";
        this.tema    = "claro";
        this.version = "1.0.0";
    }

    // 4. El método que controla que solo exista UNA instancia
    public static ConfiguracionApp getInstance() {
        // ← ¿Qué va aquí adentro? (mira el Logger del ejercicio resuelto)
        if (instancia == null){
            instancia = new ConfiguracionApp();
        }
        return instancia;
    }

    // 5. Getters y Setters normales
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) {
      this.idioma = idioma;
    }

    public String getTema() {
        return tema;
    }

    public String getVersion() {
        return version;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    // 6. El método que te falta implementar
    public void resetConfig() {
        // ← Restaura idioma, tema y version a sus valores por defecto
        this.idioma  = "es";
        this.tema    = "claro";
        this.version = "1.0.0";
    }

    @Override
    public String toString() {
        return "Config [idioma=" + idioma + ", tema=" + tema + ", version=" + version + "]";
    }
}