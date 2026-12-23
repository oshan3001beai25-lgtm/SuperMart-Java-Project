package supermarket.app;

import supermarket.repository.*;
import supermarket.service.*;
import supermarket.ui.*;
import supermarket.util.DBConnection;

import java.util.Scanner;
import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
            } else {
                System.out.println("Database connected successfully!");
            }

            ProductRepository productRepo =
                new ProductRepository("data/products.csv");

            CategoryRepository categoryRepo =
                new CategoryRepository();

            InventoryRepository inventoryRepo =
                new InventoryRepository("data/inventory.csv");

            SalesRepository salesRepo =
                new SalesRepository("data/sales.csv");

            ProductService products =
                new ProductService(productRepo, categoryRepo);

            InventoryService inventory =
                new InventoryService(inventoryRepo);

            BarcodeService barcode =
                new BarcodeService(products);

            CartService carts =
                new CartService(inventory);

            DiscountService discounts =
                new DiscountService();

            TaxService taxes =
                new TaxService();

            BillingService billing =
                new BillingService(carts, discounts, taxes);

            PaymentService payments =
                new PaymentService();

            ReceiptService receipts =
                new ReceiptService();

            SalesReportService reports =
                new SalesReportService(salesRepo);

            TablePrinter printer =
                new TablePrinter(inventory);

            MainMenu menu = new MainMenu(
                new InputHelper(scanner),
                products,
                inventory,
                barcode,
                carts,
                billing,
                payments,
                receipts,
                reports,
                new SalesRepositoryBridge(salesRepo),
                printer
            );

            menu.run();

        } catch (Exception e) {

            System.out.println("Application Error: " + e.getMessage());
            e.printStackTrace();

        } finally {
            scanner.close();
        }
    }
}