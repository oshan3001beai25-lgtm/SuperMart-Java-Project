package supermarket.model;

public class TaxRate {
    private final String category; private final double rate;
    public TaxRate(String category,double rate){if(rate<0)throw new IllegalArgumentException("GST cannot be negative");this.category=category;this.rate=rate;}
    public String getCategory(){return category;} public double getRate(){return rate;}
}
