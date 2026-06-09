package decorator;

import java.util.Arrays;

public class CountWords extends TextDecorator{
    public CountWords(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return count(text.getContent());
    }

    @Override
    public int getLongitude() {
        return getContent().length();
    }

    private String count(String text){
        long numPalabras = Arrays.stream(text.split(" ")).count();
        return "[" + numPalabras + " palabras] " + text;
    }
}
