/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author saarika
 */
public class Cafepage {
    private String Name;
    private String FoodItem;
    private int Price;
    private int ItemID;
    
    //constructor for the menu table
    
    public Cafepage (String Name, String FoodItem, int Price,int ItemID){
        this.Name = Name;
        this.FoodItem = FoodItem;
        this.Price = Price;
        this.ItemID = ItemID;
    }
    
    //Getter part for the cafepage
    
    public String getName(){
        return Name;
    }
    public String getFoodItem(){
        return FoodItem;
    }
    public int getPrice(){
        return Price;
    }
    public int getItemID(){
        return ItemID;
    }
    
    //Setter part for the Cafepage
    
    public void setName(String Name){
        this.Name = Name;
    }
    public void setFoodItem(String FoodItem){
        this.FoodItem = FoodItem;
    }
    public void setPrice(int Price){
        this.Price = Price;
    }
    public void setItemId(int ItemID){
        this.ItemID = ItemID;
    }
}
