/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author saarika
 */
public class Logic {
    private String FullName;
    private String FoodName;
    private int Amount;
    private int ID;
    //constructor part for Logic 
    public Logic (String FullName, String FoodName, int Amount, int ID){
        this.FoodName = FoodName;
        this.FullName = FullName;
        this.Amount = Amount;
        this.ID = ID;
    }
    //getter part for logic 
    public String getFullName(){
        return FullName;
    }
    public String getFoodName(){
        return FoodName;
    }
    public int getAmount(){
        return Amount;
    }
    public int getID(){
       return ID; 
    }  
    //Setter part for logic
    public void setFullName(String FullName){
        this.FullName = FullName;
    }
    public void setFoodName(String FoodName){
        this.FoodName = FoodName;
    }
    public void setAmount(int Amount){
        this.Amount = Amount;
    }
    public void setID(int ID){
        this.ID = ID;
    } 
        
}
