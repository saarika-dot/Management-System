/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import java.util.LinkedList;
import javax.swing.table.DefaultTableModel;
import Model.OrderModel;
/**
 *
 * @author saarika
 */
public class OrderController {
    // Shared data structure
    private LinkedList<OrderModel> orderQueue = new LinkedList<>();

    // CREATE: Add order to Queue
    public void addOrder(OrderModel order) {
        orderQueue.add(order);
    }

    // DELETE: Remove from Queue by ID
    public void deleteOrderById(String id) {
        orderQueue.removeIf(order -> order.getItemId().equals(id));
    }
    // SEARCH: Linear Search that handles NULL values safely
    public int searchByName(DefaultTableModel model, String name) {
        for (int i = 0; i < model.getRowCount(); i++) {
            Object value = model.getValueAt(i, 0); // FullName column
            if (value != null && value.toString().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }
    public int searchByPrice(DefaultTableModel model, String price) {
    for (int i = 0; i < model.getRowCount(); i++) {
        // Safe check: Ensure the cell (Column 2: Price) is not null before converting to String
        Object priceValue = model.getValueAt(i, 2); 
        
        if (priceValue != null && priceValue.toString().equals(price)) {
            return i; // Found the row index
        }
    }
    return -1; // Not found
}
    // SORT: Bubble Sort for the Table Model
    public void sortTable(DefaultTableModel model, boolean isAscending) {
        int rowCount = model.getRowCount();
        for (int i = 0; i < rowCount - 1; i++) {
            for (int j = 0; j < rowCount - i - 1; j++) {
                String val1 = model.getValueAt(j, 0).toString();
                String val2 = model.getValueAt(j + 1, 0).toString();
                
                boolean swap = isAscending ? val1.compareToIgnoreCase(val2) > 0 
                                           : val1.compareToIgnoreCase(val2) < 0;
                if (swap) {
                    for (int k = 0; k < model.getColumnCount(); k++) {
                        Object temp = model.getValueAt(j, k);
                        model.setValueAt(model.getValueAt(j+1, k), j, k);
                        model.setValueAt(temp, j+1, k);
                    }
                }
            }
        }
    }
    public void sortTableDesc(DefaultTableModel model) {
    int rowCount = model.getRowCount();
    for (int i = 0; i < rowCount - 1; i++) {
        for (int j = 0; j < rowCount - i - 1; j++) {
            // Get values as Objects first to check for nulls
            Object obj1 = model.getValueAt(j, 0); // Column 0: FullName
            Object obj2 = model.getValueAt(j + 1, 0);

            // Only compare if BOTH rows have data
            if (obj1 != null && obj2 != null) {
                String name1 = obj1.toString();
                String name2 = obj2.toString();

                // Swap if name1 is LESS than name2 (Z-A order)
                if (name1.compareToIgnoreCase(name2) < 0) { 
                    for (int k = 0; k < model.getColumnCount(); k++) {
                        Object temp = model.getValueAt(j, k);
                        model.setValueAt(model.getValueAt(j + 1, k), j, k);
                        model.setValueAt(temp, j + 1, k);
                    }
                }
            }
        }
    }
  }
}
