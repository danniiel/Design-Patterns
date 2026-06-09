package decorator;


public class Main {
    public static void main(String[] args) {
        Text text = new Encrypted(
                new CountWords(
                        new WithEdges(
                                new Uppercase(
                                        new Cropped(
                                                new SimpleText("  hola mundo  "))))));

        System.out.println(text.getContent());
        System.out.println(text.getLongitude());
    }
}
