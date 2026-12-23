package supermarket.model;

import java.util.*;
public class Cart {
    private final String cartId; private final Map<String,CartItem> items=new LinkedHashMap<>();
    public Cart(String cartId){this.cartId=cartId;}
    public String getCartId(){return cartId;} public Collection<CartItem> getItems(){return Collections.unmodifiableCollection(items.values());}
    public void add(Product p,int qty){CartItem item=items.get(p.getProductCode());if(item==null)items.put(p.getProductCode(),new CartItem(p,qty));else item.setQuantity(item.getQuantity()+qty);}
    public void remove(String code){items.remove(code);} public boolean isEmpty(){return items.isEmpty();}
    public void update(String code,int qty){CartItem i=items.get(code);if(i==null)throw new IllegalArgumentException("Item not in cart");if(qty<=0)throw new IllegalArgumentException("Quantity must be positive");i.setQuantity(qty);}
    public double subtotal(){return items.values().stream().mapToDouble(CartItem::getLineTotal).sum();}
}
