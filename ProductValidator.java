package supermarket.util;

import supermarket.model.Product;
public class ProductValidator {
    public static void validate(Product p){if(p==null)throw new IllegalArgumentException("Product is required");if(p.getPrice()<0)throw new IllegalArgumentException("Invalid price");}
    public static void validateQuantity(int q){if(q<=0)throw new IllegalArgumentException("Quantity must be greater than zero");}
}
