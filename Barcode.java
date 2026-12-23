package supermarket.model;

public class Barcode {
    private final String value;
    public Barcode(String value){if(value==null||!value.matches("[A-Za-z0-9-]{4,30}"))throw new IllegalArgumentException("Barcode must contain 4-30 letters, digits or hyphens");this.value=value;}
    public String getValue(){return value;}
    @Override public String toString(){return value;}
}
