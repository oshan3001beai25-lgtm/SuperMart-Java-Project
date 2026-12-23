package supermarket.model;

public class Category {
    private final String name; private String description;
    public Category(String name,String description){if(name==null||name.isBlank())throw new IllegalArgumentException("Category name required");this.name=name;this.description=description==null?"":description;}
    public String getName(){return name;} public String getDescription(){return description;} public void setDescription(String d){description=d;}
    @Override public String toString(){return name+" - "+description;}
}
