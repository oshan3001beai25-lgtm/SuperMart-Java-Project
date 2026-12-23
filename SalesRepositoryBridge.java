package supermarket.ui;

import supermarket.model.*;
import supermarket.repository.SalesRepository;
import supermarket.util.DBConnection;

import java.sql.*;

public class SalesRepositoryBridge {

    private final SalesRepository repo;

    public SalesRepositoryBridge(SalesRepository repo) {
        this.repo = repo;
    }

    public boolean record(Bill bill, Payment payment) {

        String billSql =
            "INSERT INTO bills (bill_number, customer_name, cashier_name, bill_date, subtotal, discount, gst_amount, total_amount) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        String itemSql =
            "INSERT INTO bill_items (bill_id, product_code, product_name, quantity, unit_price, gst_rate, line_total) VALUES (?, ?, ?, ?, ?, ?, ?)";

        String paymentSql =
            "INSERT INTO payments (bill_id, payment_method, payment_status, payment_date) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return false;
            }

            con.setAutoCommit(false);

            try {

                int billId;

                // Save bill
                try (PreparedStatement ps = con.prepareStatement(
                        billSql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setString(1, bill.getBillNumber());
                    ps.setString(2, bill.getCustomerName());
                    ps.setString(3, bill.getCashierName());
                    ps.setTimestamp(
                        4, Timestamp.valueOf(bill.getCreatedAt())
                    );
                    ps.setDouble(5, bill.getSubtotal());
                    ps.setDouble(6, bill.getDiscount());
                    ps.setDouble(7, bill.getGst());
                    ps.setDouble(8, bill.getTotal());

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                "Bill ID not generated"
                            );
                        }

                        billId = rs.getInt(1);
                    }
                }

                // Save bill items
                try (PreparedStatement ps =
                        con.prepareStatement(itemSql)) {

                    for (BillItem item : bill.getItems()) {

                        ps.setInt(1, billId);
                        ps.setString(2, item.getProductCode());
                        ps.setString(3, item.getName());
                        ps.setInt(4, item.getQuantity());
                        ps.setDouble(5, item.getUnitPrice());
                        ps.setDouble(6, item.getGstRate());
                        ps.setDouble(7, item.getLineTotal());

                        ps.addBatch();
                    }

                    ps.executeBatch();
                }

                // Save payment
                try (PreparedStatement ps =
                        con.prepareStatement(paymentSql)) {

                    ps.setInt(1, billId);
                    ps.setString(2, payment.getMethod().name());
                    ps.setString(3, payment.getStatus().name());
                    ps.setTimestamp(
                        4, Timestamp.valueOf(payment.getTime())
                    );

                    ps.executeUpdate();
                }

                // Commit transaction
                con.commit();

                // Update in-memory sales repository
                repo.add(new Sale(
                    bill.getBillNumber(),
                    bill.getBillNumber(),
                    bill.getCustomerName(),
                    bill.getCashierName(),
                    payment.getMethod().name(),
                    bill.getTotal()
                ));

                System.out.println(
                    "Bill, items and payment saved successfully!"
                );

                return true;

            } catch (Exception e) {

                con.rollback();

                System.out.println(
                    "Saving failed: " + e.getMessage()
                );

                return false;
            }

        } catch (Exception e) {

            System.out.println(
                "Database error: " + e.getMessage()
            );

            return false;
        }
    }
}