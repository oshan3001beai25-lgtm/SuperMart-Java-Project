package supermarket.model;

public class SaleItem {
    private final String saleId,productCode,productName; private final int quantity; private final double unitPrice;
    public SaleItem(String saleId,String code,String name,int quantity,double price){this.saleId=saleId;productCode=code;productName=name;this.quantity=quantity;unitPrice=price;}
    public String getSaleId(){return saleId;} public String getProductCode(){return productCode;} public String getProductName(){return productName;} public int getQuantity(){return quantity;} public double getUnitPrice(){return unitPrice;}
}
