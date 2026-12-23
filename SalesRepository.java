package supermarket.repository;

import supermarket.model.Sale; import supermarket.util.FileStorageUtil; import java.util.*;
public class SalesRepository {
    private final String file; private final List<Sale> sales=new ArrayList<>();
    public SalesRepository(String file){this.file=file;for(String s:FileStorageUtil.readLines(file)){try{sales.add(Sale.fromCsv(s));}catch(Exception ignored){}}}
    public void add(Sale s){sales.add(s);FileStorageUtil.appendLine(file,s.toCsv());}
    public List<Sale> findAll(){return new ArrayList<>(sales);}
}
