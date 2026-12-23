package supermarket.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import supermarket.model.Product;
import supermarket.util.DBConnection;

public class ProductRepository {

    private List<Product> products = new ArrayList<>();

    // Default constructor
    public ProductRepository() {
        load();
    }

    // Constructor required by Main.java
    public ProductRepository(String filePath) {
        this();
    }

    // Load products from MySQL
    public void load() {

        products.clear();

        String sql = "SELECT * FROM products WHERE status='ACTIVE'";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Product p = new Product(
                    rs.getString("product_code"),
                    rs.getString("name"),
                    rs.getString("barcode"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getDouble("gst_rate")
                );

                products.add(p);
            }

            System.out.println("Products Loaded: " + products.size());

        } catch (SQLException e) {
            System.out.println("Error loading products: " + e.getMessage());
        }
    }

    // Get all products
    public List<Product> findAll() {
        load();
        return products;
    }

    // Find product by code
    public Product findByCode(String code) {

        String sql = "SELECT * FROM products WHERE product_code=? AND status='ACTIVE'";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return null;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, code);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Product(
                    rs.getString("product_code"),
                    rs.getString("name"),
                    rs.getString("barcode"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getDouble("gst_rate")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // Find product by barcode
    public Product findByBarcode(String barcode) {

        String sql = "SELECT * FROM products WHERE barcode=? AND status='ACTIVE'";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return null;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, barcode);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Product(
                    rs.getString("product_code"),
                    rs.getString("name"),
                    rs.getString("barcode"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getDouble("gst_rate")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // Add product
    public boolean add(Product p) {

        String sql = "INSERT INTO products " +
            "(product_code, name, barcode, category, price, gst_rate, status) " +
            "VALUES (?, ?, ?, ?, ?, ?, 'ACTIVE')";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return false;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getProductCode());
            ps.setString(2, p.getName());
            ps.setString(3, p.getBarcode());
            ps.setString(4, p.getCategory());
            ps.setDouble(5, p.getPrice());
            ps.setDouble(6, p.getGstRate());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to add product: " + e.getMessage());
            return false;
        }
    }

    // Update product
    public boolean update(Product p) {

        String sql = "UPDATE products SET name=?, barcode=?, " +
            "category=?, price=?, gst_rate=? WHERE product_code=?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return false;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setString(2, p.getBarcode());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setDouble(5, p.getGstRate());
            ps.setString(6, p.getProductCode());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to update product: " + e.getMessage());
            return false;
        }
    }

    // Deactivate product
    public boolean deactivate(String code) {

        String sql = "UPDATE products SET status='INACTIVE' WHERE product_code=?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return false;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, code);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to deactivate: " + e.getMessage());
            return false;
        }
    }

    // Delete method required by ProductService
    public void delete(String code) {
        deactivate(code);
    }
}