package supermarket.service;

import supermarket.model.*;
import supermarket.util.DBConnection;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.sql.*;

public class BillingService {

    private final CartService carts;
    private final DiscountService discounts;
    private final TaxService taxes;

    private final AtomicLong sequence = new AtomicLong(1000);

    public BillingService(CartService c, DiscountService d, TaxService t) {
        carts = c;
        discounts = d;
        taxes = t;

        sequence.set(loadLastBillNumber());
    }

    private long loadLastBillNumber() {

        String sql = "SELECT COALESCE(MAX(CAST(SUBSTRING(bill_number, 4) AS UNSIGNED)), 1000) FROM bills WHERE bill_number LIKE 'SM-%'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getLong(1);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                "Unable to load last bill number: " + e.getMessage()
            );
        }

        return 1000;
    }

    public Bill preview(String customer, String cashier, String promo) {

        Cart cart = carts.getCart();

        if (cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        double subtotal = cart.subtotal();

        double discount =
            discounts.calculateDiscount(subtotal, promo);

        double gst =
            taxes.calculateGST(cart.getItems(), discount);

        List<BillItem> items = new ArrayList<>();

        for (CartItem i : cart.getItems()) {

            items.add(new BillItem(
                i.getProduct().getProductCode(),
                i.getProduct().getName(),
                i.getQuantity(),
                i.getProduct().getPrice(),
                i.getProduct().getGstRate()
            ));
        }

        String billNumber =
            "SM-" + sequence.incrementAndGet();

        return new Bill(
            billNumber,
            customer,
            cashier,
            items,
            subtotal,
            discount,
            gst,
            subtotal - discount + gst
        );
    }

    public void clearCart() {
        carts.clear();
    }
}