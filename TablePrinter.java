package supermarket.ui;

import supermarket.model.*;
import supermarket.service.InventoryService;
import java.util.*;

public class TablePrinter {

    private final InventoryService inventory;

    public TablePrinter(InventoryService inventory) {
        this.inventory = inventory;
    }

    public void products(List<Product> products) {

        System.out.println("\n----------------------- PRODUCT LIST -----------------------");

        System.out.printf(
            "%-10s %-22s %-14s %-16s %10s %8s %10s%n",
            "CODE", "NAME", "BARCODE", "CATEGORY",
            "PRICE", "GST", "QUANTITY"
        );

        System.out.println(
            "-----------------------------------------------------------------------------------------------"
        );

        for (Product p : products) {

            System.out.printf(
                "%-10s %-22s %-14s %-16s Rs.%7.2f %7.1f%% %10d%n",
                p.getProductCode(),
                p.getName(),
                p.getBarcode(),
                p.getCategory(),
                p.getPrice(),
                p.getGstRate(),
                inventory.getAvailable(p.getProductCode())
            );
        }

        System.out.println(
            "-----------------------------------------------------------------------------------------------"
        );
    }

    public void cart(Cart cart) {

        System.out.printf(
            "%-24s %5s %10s%n",
            "PRODUCT", "QTY", "AMOUNT"
        );

        for (CartItem i : cart.getItems()) {

            System.out.printf(
                "%-24s %5d %10.2f%n",
                i.getProduct().getName(),
                i.getQuantity(),
                i.getLineTotal()
            );
        }

        System.out.printf(
            "Subtotal: Rs.%.2f%n",
            cart.subtotal()
        );
    }
}