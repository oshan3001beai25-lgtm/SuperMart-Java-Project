package supermarket.service;

import supermarket.model.*; import java.time.LocalDate;
public class DiscountService {
    private Promotion active;
    public DiscountService(){active=new Promotion("SAVE10","10% off bills above Rs. 500",new Discount("SAVE10",10,true),500,LocalDate.of(2099,12,31));}
    public Promotion getActivePromotion(){return active;}
    public double calculateDiscount(double subtotal,String code){if(code==null||code.isBlank())return 0;if(active!=null&&active.getCode().equalsIgnoreCase(code)&&active.isValid(subtotal))return active.getDiscount().calculate(subtotal);throw new IllegalArgumentException("Invalid promotion code or minimum purchase not reached");}
}
