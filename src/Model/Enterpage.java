/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import javax.swing.*;

/**
 *
 * @author saarika
 */

public class Enterpage {
    private String name;
    private String address;
    private String password;
    
    //this part is constructor
    public Enterpage(String name, String address, String password) {
        this.name = name;
        this.address = address;
        this.password = password;
    }
    //to check the null value trim is used to prevent space 
    public boolean isValid() {
        return name != null && !name.trim().isEmpty() &&
               address != null && !address.trim().isEmpty() &&
               password != null && !password.trim().isEmpty();
    }
    
}
