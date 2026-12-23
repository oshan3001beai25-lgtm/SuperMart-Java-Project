
package supermarket.service;

import supermarket.model.InventoryItem;
import java.util.List;

public class LowStockMonitor implements Runnable {

    private final InventoryService inventory;

    public LowStockMonitor(InventoryService inventory) {
        this.inventory = inventory;
    }

    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            // Background low-stock checking
            List<InventoryItem> lowStock = inventory.getLowStock();

            // Alerts are displayed through the Admin menu
            // to avoid interrupting keyboard input.

            try {
                Thread.sleep(30000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
