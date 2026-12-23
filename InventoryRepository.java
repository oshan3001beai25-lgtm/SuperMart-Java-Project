package supermarket.repository;

import supermarket.model.InventoryItem;
import supermarket.util.DBConnection;
import java.util.*;
import java.sql.*;

public class InventoryRepository {

    private final Map<String, InventoryItem> stock = new LinkedHashMap<>();

    public InventoryRepository(String file) {
        loadFromDatabase();
    }

    private void loadFromDatabase() {
        String sql = "SELECT product_code, quantity, reorder_level FROM inventory";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String code = rs.getString("product_code");
                int quantity = rs.getInt("quantity");
                int reorder = rs.getInt("reorder_level");

                stock.put(code, new InventoryItem(code, quantity, reorder));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to load inventory from MySQL", e);
        }
    }

    public void saveAll() {
        String sql = "INSERT INTO inventory (product_code, quantity, reorder_level) "
                   + "VALUES (?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE quantity = VALUES(quantity), "
                   + "reorder_level = VALUES(reorder_level)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (InventoryItem i : stock.values()) {
                ps.setString(1, i.getProductCode());
                ps.setInt(2, i.getQuantity());
                ps.setInt(3, i.getReorderLevel());
                ps.addBatch();
            }

            ps.executeBatch();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to save inventory to MySQL", e);
        }
    }

    public void add(InventoryItem i) {
        stock.put(i.getProductCode(), i);
        saveAll();
    }

    public InventoryItem find(String code) {
        return stock.get(code);
    }

    public List<InventoryItem> findAll() {
        return new ArrayList<>(stock.values());
    }
}