package decorator;

public class Cropped extends TextDecorator{
    public Cropped(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return text.getContent().trim();
    }

    @Override
    public int getLongitude() {
        return getContent().length();
    }
}
