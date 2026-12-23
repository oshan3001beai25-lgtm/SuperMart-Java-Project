package supermarket.model;

public class BillItem {
    private final String productCode,name; private final int quantity; private final double unitPrice,gstRate,lineTotal;
    public BillItem(String code,String name,int quantity,double price,double gstRate){this.productCode=code;this.name=name;this.quantity=quantity;this.unitPrice=price;this.gstRate=gstRate;this.lineTotal=quantity*price;}
    public String getProductCode(){return productCode;} public String getName(){return name;} public int getQuantity(){return quantity;} public double getUnitPrice(){return unitPrice;} public double getGstRate(){return gstRate;} public double getLineTotal(){return lineTotal;}
}
