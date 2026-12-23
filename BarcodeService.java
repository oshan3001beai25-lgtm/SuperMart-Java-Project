package supermarket.service;

import supermarket.model.Product;
public class BarcodeService {
    private final ProductService products;
    public BarcodeService(ProductService products){this.products=products;}
    public Product scan(String barcode){Product p=products.searchByBarcode(barcode);if(p==null)throw new IllegalArgumentException("Barcode not found");return p;}
}
