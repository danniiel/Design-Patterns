package decorator;


public class WithEdges extends TextDecorator{

    public WithEdges(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return withEdge(text.getContent());
    }

    @Override
    public int getLongitude() {
        return this.getContent().length();
    }

    private String withEdge(String text){
        return "***".concat(text).concat("***");
    }
}
