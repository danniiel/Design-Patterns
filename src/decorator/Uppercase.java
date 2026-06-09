package decorator;

public class Uppercase extends TextDecorator {


    public Uppercase(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return text.getContent().toUpperCase();
    }

    @Override
    public int getLongitude() {
        return getContent().length();
    }
}
