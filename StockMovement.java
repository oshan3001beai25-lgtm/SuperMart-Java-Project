package supermarket.model;

import java.time.LocalDateTime;
public class StockMovement {
    private final String productCode; private final int quantity; private final StockMovementType type; private final LocalDateTime time;
    public StockMovement(String code,int quantity,StockMovementType type){this.productCode=code;this.quantity=quantity;this.type=type;this.time=LocalDateTime.now();}
    public String getProductCode(){return productCode;} public int getQuantity(){return quantity;} public StockMovementType getType(){return type;} public LocalDateTime getTime(){return time;}
}
