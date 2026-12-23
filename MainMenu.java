package supermarket.ui;

import supermarket.model.*;
import supermarket.service.*;
import java.util.*;

public class MainMenu {

    private final InputHelper in;
    private final ProductService products;
    private final InventoryService inventory;
    private final BarcodeService barcode;
    private final CartService carts;
    private final BillingService billing;
    private final PaymentService payments;
    private final ReceiptService receipts;
    private final SalesReportService reports;
    private final SalesRepositoryBridge salesBridge;
    private final TablePrinter printer;

    public MainMenu(InputHelper in, ProductService products,
            InventoryService inventory, BarcodeService barcode,
            CartService carts, BillingService billing,
            PaymentService payments, ReceiptService receipts,
            SalesReportService reports, SalesRepositoryBridge bridge,
            TablePrinter printer) {

        this.in = in;
        this.products = products;
        this.inventory = inventory;
        this.barcode = barcode;
        this.carts = carts;
        this.billing = billing;
        this.payments = payments;
        this.receipts = receipts;
        this.reports = reports;
        this.salesBridge = bridge;
        this.printer = printer;
    }

    public void run() {

        while (true) {

            System.out.println("\n========== SUPERMART ==========");
            System.out.println("1. Admin menu");
            System.out.println("2. Cashier menu");
            System.out.println("3. Exit");

            int c = in.readInt("Choice: ");

            try {

                if (c == 1) {
                    admin();
                }
                else if (c == 2) {
                    cashier();
                }
                else if (c == 3) {
                    System.out.println("Goodbye!");
                    return;
                }
                else {
                    System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ADMIN MENU
    private void admin() {

        while (true) {

            System.out.println("\n--- ADMIN ---");
            System.out.println("1 Add product");
            System.out.println("2 View products");
            System.out.println("3 Update product");
            System.out.println("4 Deactivate product");
            System.out.println("5 Restock");
            System.out.println("6 Low stock report");
            System.out.println("7 Daily sales report");
            System.out.println("8 Back");

            int c = in.readInt("Choice: ");

            try {

                switch (c) {

                    case 1: {

                        String code = in.readText("Code: ");
                        String name = in.readText("Name: ");
                        String bar = in.readText("Barcode: ");
                        String cat = in.readText("Category: ");

                        double price = in.readDouble("Price: ");
                        double gst = in.readDouble("GST %: ");

                        products.addProduct(
                            new Product(code, name, bar, cat, price, gst)
                        );

                        inventory.addInitialStock(
                            code, in.readInt("Opening stock: "), 5
                        );

                        System.out.println("Product added successfully!");
                        break;
                    }

                    case 2: {

                        System.out.println("\n--- ALL PRODUCTS WITH STOCK ---");
                        printer.products(products.getAllProducts());
                        break;
                    }

                    case 3: {

                        printer.products(products.getAllProducts());

                        String code = in.readText(
                            "Enter product code to update: "
                        );

                        String name = in.readText("New name: ");
                        double price = in.readDouble("New price: ");
                        double gst = in.readDouble("New GST %: ");

                        products.updateProduct(code, name, price, gst);

                        System.out.println("Product updated successfully!");
                        break;
                    }

                    case 4: {

                        String code = in.readText("Code: ");
                        products.deleteProduct(code);

                        System.out.println("Product deactivated successfully!");
                        break;
                    }

                    case 5: {

                        String code = in.readText("Code: ");
                        int qty = in.readInt("Quantity: ");

                        inventory.restock(code, qty);

                        System.out.println("Stock restocked successfully!");
                        System.out.println(
                            "Available Stock: " +
                            inventory.getAvailable(code)
                        );
                        break;
                    }

                    case 6: {

                        List<InventoryItem> lowStock =
                            inventory.getLowStock();

                        if (lowStock.isEmpty()) {
                            System.out.println("No low-stock products found.");
                        }
                        else {

                            System.out.println("\n--- LOW STOCK REPORT ---");

                            for (InventoryItem i : lowStock) {

                                System.out.println(
                                    i.getProductCode()
                                    + " | Stock: " + i.getQuantity()
                                    + " | Reorder Level: "
                                    + i.getReorderLevel()
                                );
                            }
                        }

                        break;
                    }

                    case 7: {

                        SalesReport r = reports.dailyReport(
                            java.time.LocalDate.now()
                        );

                        System.out.printf(
                            "%s | Bills: %d | Revenue: Rs.%.2f%n",
                            r.getDate(),
                            r.getTransactionCount(),
                            r.getRevenue()
                        );

                        break;
                    }

                    case 8:
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // CASHIER MENU
    private void cashier() {

        while (true) {

            System.out.println("\n--- CASHIER ---");
            System.out.println("1 Scan/add product");
            System.out.println("2 View cart");
            System.out.println("3 Remove item");
            System.out.println("4 Checkout");
            System.out.println("5 Back");

            int c = in.readInt("Choice: ");

            try {

                switch (c) {

                    case 1: {

                        System.out.println("\n--- AVAILABLE PRODUCTS ---");

                        printer.products(products.getAllProducts());

                        String code = in.readText(
                            "Enter barcode or product code: "
                        );

                        Product p = products.searchByCode(code);

                        if (p == null) {
                            p = barcode.scan(code);
                        }

                        if (p == null) {
                            System.out.println("Product not found.");
                            break;
                        }

                        int quantity = in.readInt("Quantity: ");

                        carts.addProduct(p, quantity);

                        System.out.println(
                            "Product added to cart successfully!"
                        );

                        break;
                    }

                    case 2:

                        printer.cart(carts.getCart());
                        break;

                    case 3: {

                        String code = in.readText("Product code: ");

                        carts.removeProduct(code);

                        System.out.println(
                            "Item removed from cart successfully!"
                        );

                        break;
                    }

                    case 4:

                        checkout();
                        break;

                    case 5:
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // CHECKOUT
    private void checkout() {

        if (carts.getCart().getItems().isEmpty()) {

            System.out.println("Cart is empty. Add products first.");
            return;
        }

        String cashier = in.readText("Cashier name: ");

        String customer = "Walk-in Customer";

        String promo = in.readText(
            "Promotion code (Enter to skip): "
        );

        if (promo.isBlank()) {
            promo = null;
        }

        Bill bill = billing.preview(customer, cashier, promo);

        System.out.printf(
            "Subtotal Rs.%.2f | Discount Rs.%.2f | GST Rs.%.2f | TOTAL Rs.%.2f%n",
            bill.getSubtotal(),
            bill.getDiscount(),
            bill.getGst(),
            bill.getTotal()
        );

        int m = in.readInt(
            "Payment: 1 Cash  2 UPI  3 Card: "
        );

        PaymentMethod method =
            m == 2 ? PaymentMethod.UPI
            : m == 3 ? PaymentMethod.CARD
            : PaymentMethod.CASH;

        Payment payment = payments.process(
            bill, method, true
        );

        if (payment.getStatus() != PaymentStatus.SUCCESS) {

            System.out.println("Payment failed. Stock unchanged.");
            return;
        }

        // SAVE BILL IN DATABASE
        boolean saved = salesBridge.record(bill, payment);

        if (!saved) {

            System.out.println(
                "Sale not completed. Database saving failed."
            );

            System.out.println(
                "Cart has been kept. Please try again."
            );

            return;
        }

        // REDUCE STOCK AFTER DATABASE SAVE
        for (BillItem i : bill.getItems()) {

            inventory.reduceAfterSale(
                i.getProductCode(),
                i.getQuantity()
            );
        }

        System.out.println("\nPayment successful!");
        System.out.println("Sale completed successfully!");

        System.out.println(
            receipts.generate(bill, payment)
        );

        billing.clearCart();
    }
}