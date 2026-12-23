package supermarket.model;

import java.time.LocalDate;
public class Promotion {
    private final String code,description; private final Discount discount; private final double minimumPurchase; private final LocalDate validUntil;
    public Promotion(String code,String description,Discount discount,double minimumPurchase,LocalDate validUntil){this.code=code;this.description=description;this.discount=discount;this.minimumPurchase=minimumPurchase;this.validUntil=validUntil;}
    public String getCode(){return code;} public String getDescription(){return description;} public Discount getDiscount(){return discount;}
    public boolean isValid(double amount){return amount>=minimumPurchase&&(validUntil==null||!LocalDate.now().isAfter(validUntil));}
}
