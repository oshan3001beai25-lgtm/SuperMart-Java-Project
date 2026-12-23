package supermarket.model;

import java.time.LocalDateTime;
public class Payment {
    private final String paymentId,billNumber; private final double amount; private final PaymentMethod method; private PaymentStatus status; private final LocalDateTime time;
    public Payment(String id,String bill,double amount,PaymentMethod method){this.paymentId=id;billNumber=bill;this.amount=amount;this.method=method;status=PaymentStatus.PENDING;time=LocalDateTime.now();}
    public String getPaymentId(){return paymentId;} public String getBillNumber(){return billNumber;} public double getAmount(){return amount;} public PaymentMethod getMethod(){return method;} public PaymentStatus getStatus(){return status;} public void setStatus(PaymentStatus s){status=s;} public LocalDateTime getTime(){return time;}
}
