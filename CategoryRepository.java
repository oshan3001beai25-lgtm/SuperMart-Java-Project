package supermarket.repository;

import supermarket.model.Category; import java.util.*;
public class CategoryRepository {
    private final Map<String,Category> categories=new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    public CategoryRepository(){for(String c:List.of("Grocery","Dairy","Beverages","Snacks","Personal Care","Household"))categories.put(c,new Category(c,"General "+c+" products"));}
    public void add(Category c){if(categories.containsKey(c.getName()))throw new IllegalArgumentException("Category exists");categories.put(c.getName(),c);}
    public List<Category> findAll(){return new ArrayList<>(categories.values());}
    public Category find(String name){return categories.get(name);}
}
