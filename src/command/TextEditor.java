package command;

public class TextEditor {
    private StringBuilder content = new StringBuilder();

    public void write(String texto) {
        content.append(texto);
        System.out.println("✏️  [Editor] Contenido: " + content);
    }

    public void deleteLatest(int amount) {
        int start = Math.max(0, content.length() - amount);
        content.delete(start, content.length());
        System.out.println("🗑️  [Editor] Contenido: " + content);
    }

    public void replace(String oldValue, String newValue) {
        String result = content.toString().replace(oldValue, newValue);
        content = new StringBuilder(result);
        System.out.println("🔄 [Editor] Contenido: " + content);
    }

    public String getContent() { return content.toString(); }
}
