package supermarket.service;

import supermarket.model.*; import java.util.*;
public class TaxService {
    public double calculateGST(Collection<CartItem> items,double discount){double subtotal=items.stream().mapToDouble(CartItem::getLineTotal).sum();double ratio=subtotal==0?0:Math.max(0,(subtotal-discount)/subtotal);double tax=0;for(CartItem i:items)tax+=i.getLineTotal()*ratio*i.getProduct().getGstRate()/100.0;return tax;}
}
