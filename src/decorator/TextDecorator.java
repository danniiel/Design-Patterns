package decorator;

public abstract class TextDecorator implements Text {
    protected Text text;

    public TextDecorator(Text text) {
        this.text = text;
    }

    @Override
    public String getContent() {
        return text.getContent();
    }

    @Override
    public int getLongitude() {
        return getContent().length();
    }
}
