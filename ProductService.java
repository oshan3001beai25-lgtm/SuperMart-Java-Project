package supermarket.service;

import supermarket.model.*; import supermarket.repository.*; import supermarket.util.ProductValidator; import java.util.*;
public class ProductService {
    private final ProductRepository products; private final CategoryRepository categories;
    public ProductService(ProductRepository p,CategoryRepository c){products=p;categories=c;}
    public void addProduct(Product p){ProductValidator.validate(p);if(categories.find(p.getCategory())==null)throw new IllegalArgumentException("Unknown category. Add category first.");products.add(p);}
    public void updateProduct(String code,String name,double price,double gst){Product p=products.findByCode(code);if(p==null)throw new IllegalArgumentException("Product not found");p.setName(name);p.setPrice(price);p.setGstRate(gst);products.update(p);}
    public void deleteProduct(String code){products.delete(code);}
    public Product searchByCode(String code){return products.findByCode(code);}
    public Product searchByBarcode(String barcode){return products.findByBarcode(barcode);}
    public List<Product> getAllProducts(){return products.findAll();}
    public List<Category> getCategories(){return categories.findAll();}
}
