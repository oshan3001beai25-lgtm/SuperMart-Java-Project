package supermarket.model;

import java.util.Objects;
public class Product {
    private String productCode, name, barcode, category;
    private double price;
    private double gstRate;
    private ProductStatus status;
    public Product(String productCode, String name, String barcode, String category, double price, double gstRate) {
        if (productCode == null || productCode.isBlank() || name == null || name.isBlank()) throw new IllegalArgumentException("Product code and name are required.");
        if (price < 0 || gstRate < 0) throw new IllegalArgumentException("Price and GST cannot be negative.");
        this.productCode=productCode.trim(); this.name=name.trim(); this.barcode=barcode.trim();
        this.category=category.trim(); this.price=price; this.gstRate=gstRate; this.status=ProductStatus.ACTIVE;
    }
    public String getProductCode(){return productCode;} public String getName(){return name;}
    public String getBarcode(){return barcode;} public String getCategory(){return category;}
    public double getPrice(){return price;} public double getGstRate(){return gstRate;}
    public ProductStatus getStatus(){return status;}
    public void setName(String v){if(v==null||v.isBlank())throw new IllegalArgumentException("Name required");name=v.trim();}
    public void setBarcode(String v){barcode=v.trim();} public void setCategory(String v){category=v.trim();}
    public void setPrice(double v){if(v<0)throw new IllegalArgumentException("Price cannot be negative");price=v;}
    public void setGstRate(double v){if(v<0)throw new IllegalArgumentException("GST cannot be negative");gstRate=v;}
    public void setStatus(ProductStatus v){status=Objects.requireNonNull(v);}
    public String toCsv(){return String.join(",", productCode,name.replace(","," "),barcode,category.replace(","," "),String.valueOf(price),String.valueOf(gstRate),status.name());}
    public static Product fromCsv(String line){String[] a=line.split(",",-1); Product p=new Product(a[0],a[1],a[2],a[3],Double.parseDouble(a[4]),Double.parseDouble(a[5]));p.setStatus(ProductStatus.valueOf(a[6]));return p;}
    @Override public String toString(){return String.format("%-10s %-24s %-14s %-18s Rs.%8.2f GST %.1f%%",productCode,name,barcode,category,price,gstRate);}
}
