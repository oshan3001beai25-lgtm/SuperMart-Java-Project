package supermarket.repository;

import supermarket.model.Customer; import java.util.*;
public class CustomerRepository {
    private final Map<String,Customer> customers=new LinkedHashMap<>();
    public void add(Customer c){customers.put(c.getCustomerId(),c);}
    public Customer find(String id){return customers.get(id);}
    public List<Customer> findAll(){return new ArrayList<>(customers.values());}
}
