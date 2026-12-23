package supermarket.model;

import java.time.LocalDate;
public class SalesReport {
    private final LocalDate date; private final int transactionCount; private final double revenue;
    public SalesReport(LocalDate date,int count,double revenue){this.date=date;transactionCount=count;this.revenue=revenue;}
    public LocalDate getDate(){return date;} public int getTransactionCount(){return transactionCount;} public double getRevenue(){return revenue;}
}
