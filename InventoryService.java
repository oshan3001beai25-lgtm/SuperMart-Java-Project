package supermarket.service;

import supermarket.model.*; import supermarket.repository.InventoryRepository; import java.util.*;
public class InventoryService {
    private final InventoryRepository repo; private final List<StockMovement> movements=new ArrayList<>();
    public InventoryService(InventoryRepository repo){this.repo=repo;}
    public void addInitialStock(String code,int qty,int reorder){repo.add(new InventoryItem(code,qty,reorder));}
    public void restock(String code,int qty){InventoryItem i=require(code);i.addStock(qty);repo.saveAll();movements.add(new StockMovement(code,qty,StockMovementType.RESTOCK));}
    public void reduceAfterSale(String code,int qty){InventoryItem i=require(code);i.reduceStock(qty);repo.saveAll();movements.add(new StockMovement(code,qty,StockMovementType.SALE));}
    public int getAvailable(String code){InventoryItem i=repo.find(code);return i==null?0:i.getQuantity();}
    public List<InventoryItem> getAll(){return repo.findAll();}
    public List<InventoryItem> getLowStock(){List<InventoryItem> out=new ArrayList<>();for(InventoryItem i:repo.findAll())if(i.isLowStock())out.add(i);return out;}
    public List<StockMovement> getMovements(){return new ArrayList<>(movements);}
    private InventoryItem require(String c){InventoryItem i=repo.find(c);if(i==null)throw new IllegalArgumentException("Inventory record not found");return i;}
}
