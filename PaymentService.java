package supermarket.service;

import supermarket.model.*; import java.util.concurrent.atomic.AtomicLong;
public class PaymentService {
    private final AtomicLong ids=new AtomicLong(1);
    public Payment process(Bill bill,PaymentMethod method,boolean simulateSuccess){Payment p=new Payment("PAY-"+ids.getAndIncrement(),bill.getBillNumber(),bill.getTotal(),method);p.setStatus(simulateSuccess?PaymentStatus.SUCCESS:PaymentStatus.FAILED);return p;}
}
