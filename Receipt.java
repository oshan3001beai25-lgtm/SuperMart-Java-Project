package supermarket.model;

public class Receipt {
    private final String text;
    public Receipt(String text){this.text=text;}
    public String getText(){return text;}
    @Override public String toString(){return text;}
}
