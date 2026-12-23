package supermarket.model;

import java.time.LocalDateTime; import java.util.*;
public class Bill {
    private final String billNumber,customerName,cashierName; private final List<BillItem> items;
    private final double subtotal,discount,gst,total; private final LocalDateTime createdAt;
    public Bill(String number,String customer,String cashier,List<BillItem> items,double subtotal,double discount,double gst,double total){
        this.billNumber=number;customerName=customer;cashierName=cashier;this.items=new ArrayList<>(items);this.subtotal=subtotal;this.discount=discount;this.gst=gst;this.total=total;createdAt=LocalDateTime.now();
    }
    public String getBillNumber(){return billNumber;} public String getCustomerName(){return customerName;} public String getCashierName(){return cashierName;}
    public List<BillItem> getItems(){return Collections.unmodifiableList(items);} public double getSubtotal(){return subtotal;} public double getDiscount(){return discount;} public double getGst(){return gst;} public double getTotal(){return total;} public LocalDateTime getCreatedAt(){return createdAt;}
}
