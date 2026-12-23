package supermarket.model;

public class Discount {
    private final String name; private final double value; private final boolean percentage;
    public Discount(String name,double value,boolean percentage){if(value<0||(percentage&&value>100))throw new IllegalArgumentException("Invalid discount");this.name=name;this.value=value;this.percentage=percentage;}
    public String getName(){return name;} public double getValue(){return value;} public boolean isPercentage(){return percentage;}
    public double calculate(double amount){return Math.min(amount,percentage?amount*value/100.0:value);}
}
