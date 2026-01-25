/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author saarika
 */
public class MenuItem {
    private String fullName;
    private String itemName;
    private String itemID;
    private double price;
    
    public MenuItem(String fullName, String itemName, String itemID, double price) {
        this.fullName = fullName;
        this.itemName = itemName;
        this.itemID = itemID;
        this.price = price;
}
    public String getFullName() { return fullName; }
    public String getItemName() { return itemName; }
    public String getItemID() { return itemID; }
    public double getPrice() { return price; }
    
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setPrice(double price) { this.price = price; }
    
    public Object[] toTableRow() {
        return new Object[]{fullName, itemName, itemID, price};
    }
}
