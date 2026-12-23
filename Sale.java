package supermarket.model;

import java.time.LocalDateTime;
public class Sale {
    private final String saleId,billNumber,customerName,cashierName,paymentMethod; private final double total; private final LocalDateTime time;
    public Sale(String id,String bill,String customer,String cashier,String method,double total){saleId=id;billNumber=bill;customerName=customer;cashierName=cashier;paymentMethod=method;this.total=total;time=LocalDateTime.now();}
    public String getSaleId(){return saleId;} public String getBillNumber(){return billNumber;} public String getCustomerName(){return customerName;} public String getCashierName(){return cashierName;} public String getPaymentMethod(){return paymentMethod;} public double getTotal(){return total;} public LocalDateTime getTime(){return time;}
    public String toCsv(){return String.join(",",saleId,billNumber,customerName.replace(","," "),cashierName.replace(","," "),paymentMethod,String.valueOf(total),time.toString());}
    public static Sale fromCsv(String s){String[] a=s.split(",",-1);Sale sale=new Sale(a[0],a[1],a[2],a[3],a[4],Double.parseDouble(a[5]));return sale;}
}
