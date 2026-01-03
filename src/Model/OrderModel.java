/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author saarika
 */
public class OrderModel {
    private String name;
    private String foodItem;
    private String price;
    private String itemId;
    //this is a constructor part
    public OrderModel(String name, String foodItem, String price, String itemId) {
        this.name = name;
        this.foodItem = foodItem;
        this.price = price;
        this.itemId = itemId;
    }
    // Getters - used when you need to retrieve data
    public String getName() { return name; }
    public String getFoodItem() { return foodItem; }
    public String getPrice() { return price; }
    public String getItemId() { return itemId; }
    
}
