package supermarket.model;

public class Cashier {
    private final String cashierId,name,username,password;
    public Cashier(String id,String name,String username,String password){this.cashierId=id;this.name=name;this.username=username;this.password=password;}
    public String getCashierId(){return cashierId;} public String getName(){return name;} public String getUsername(){return username;} public boolean authenticate(String p){return password.equals(p);}
}
