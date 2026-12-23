package supermarket.model;

public class InventoryItem {
    private final String productCode; private int quantity, reorderLevel;
    public InventoryItem(String code,int quantity,int reorderLevel){if(quantity<0||reorderLevel<0)throw new IllegalArgumentException("Stock cannot be negative");productCode=code;this.quantity=quantity;this.reorderLevel=reorderLevel;}
    public String getProductCode(){return productCode;} public int getQuantity(){return quantity;} public int getReorderLevel(){return reorderLevel;}
    public void addStock(int n){if(n<=0)throw new IllegalArgumentException("Quantity must be positive");quantity+=n;}
    public void reduceStock(int n){if(n<=0||n>quantity)throw new IllegalArgumentException("Invalid or insufficient stock");quantity-=n;}
    public void setReorderLevel(int n){if(n<0)throw new IllegalArgumentException("Invalid reorder level");reorderLevel=n;}
    public boolean isLowStock(){return quantity<=reorderLevel;}
}
