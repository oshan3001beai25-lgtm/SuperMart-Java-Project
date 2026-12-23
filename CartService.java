package supermarket.service;

import supermarket.model.*; import java.util.*;
public class CartService {
    private final InventoryService inventory; private final Cart cart=new Cart("CART-"+System.currentTimeMillis());
    public CartService(InventoryService inventory){this.inventory=inventory;}
    public Cart getCart(){return cart;}
    public void addProduct(Product p,int qty){if(p==null)throw new IllegalArgumentException("Product not found");if(qty<=0)throw new IllegalArgumentException("Quantity must be positive");int existing=cart.getItems().stream().filter(i->i.getProduct().getProductCode().equals(p.getProductCode())).mapToInt(CartItem::getQuantity).sum();if(existing+qty>inventory.getAvailable(p.getProductCode()))throw new IllegalArgumentException("Insufficient stock. Available: "+inventory.getAvailable(p.getProductCode()));cart.add(p,qty);}
    public void removeProduct(String code){cart.remove(code);}
    public void updateQuantity(String code,int qty){if(qty>inventory.getAvailable(code))throw new IllegalArgumentException("Insufficient stock");cart.update(code,qty);}
    public void clear(){for(CartItem i:new ArrayList<>(cart.getItems()))cart.remove(i.getProduct().getProductCode());}
}
