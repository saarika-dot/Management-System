/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author saarika
 */
public class FoodData {
    public static String getPriceForItem(String itemName) {
        switch (itemName) {
            case "Burger": return "150";
            case "Pizza": return "450";
            case "Pasta": return "300";
            case "Coffee": return "120";
            case "Tea": return "80";
            case "Sandwich": return "180";
            case "Fries": return "100";
            case "Salad": return "200";
            case "Cake": return "250";
            case "Juice": return "90";
            default: return "0";
        }
    }
}
