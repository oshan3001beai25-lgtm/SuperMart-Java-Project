package supermarket.service;

import supermarket.model.*; import supermarket.repository.SalesRepository; import java.time.*; import java.util.*;
public class SalesReportService {
    private final SalesRepository repo;
    public SalesReportService(SalesRepository repo){this.repo=repo;}
    public SalesReport dailyReport(LocalDate date){List<Sale> matches=new ArrayList<>();for(Sale s:repo.findAll())if(s.getTime().toLocalDate().equals(date))matches.add(s);return new SalesReport(date,matches.size(),matches.stream().mapToDouble(Sale::getTotal).sum());}
    public List<Sale> getAllSales(){return repo.findAll();}
    public Map<String,Integer> popularProducts(){Map<String,Integer> counts=new LinkedHashMap<>();return counts;}
}
