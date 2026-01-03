/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author saarika
 */
public class OrderManager {
    public static void addRow(DefaultTableModel model, String name, String food, String price, String id) {
        model.addRow(new Object[]{name, food, price, id});
    }
    public static void updateRow(DefaultTableModel model, int rowIndex, String name, String food, String price, String id) {
        model.setValueAt(name, rowIndex, 0);
        model.setValueAt(food, rowIndex, 1);
        model.setValueAt(price, rowIndex, 2);
        model.setValueAt(id, rowIndex, 3);
    }
}
