package supermarket.model;

public class Customer {
    private final String customerId,name,phone;
    public Customer(String id,String name,String phone){this.customerId=id;this.name=name;this.phone=phone;}
    public String getCustomerId(){return customerId;} public String getName(){return name;} public String getPhone(){return phone;}
}
