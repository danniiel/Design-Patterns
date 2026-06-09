package decorator;

public class Encrypted extends TextDecorator{
    public Encrypted(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return applyRot13(text.getContent());
    }

    @Override
    public int getLongitude() {
        return getContent().length();
    }


    // ROT13 reemplaza cada letra por la que está 13 posiciones adelante
// A→N, B→O, ... Z→M  |  a→n, b→o, ... z→m
// Los números y símbolos NO cambian

    private String applyRot13(String text) {
        StringBuilder resultant = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                resultant.append((char) ('a' + (c - 'a' + 13) % 26));
            } else if (c >= 'A' && c <= 'Z') {
                resultant.append((char) ('A' + (c - 'A' + 13) % 26));
            } else {
                resultant.append(c); // números y símbolos sin cambio
            }
        }
        return resultant.toString();
    }
}
