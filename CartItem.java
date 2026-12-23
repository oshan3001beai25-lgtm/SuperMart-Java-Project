package supermarket.model;

public class CartItem {
    private final Product product; private int quantity;
    public CartItem(Product p,int q){if(q<=0)throw new IllegalArgumentException("Quantity must be positive");product=p;quantity=q;}
    public Product getProduct(){return product;} public int getQuantity(){return quantity;} public void setQuantity(int q){if(q<=0)throw new IllegalArgumentException("Quantity must be positive");quantity=q;}
    public double getLineTotal(){return product.getPrice()*quantity;}
}
