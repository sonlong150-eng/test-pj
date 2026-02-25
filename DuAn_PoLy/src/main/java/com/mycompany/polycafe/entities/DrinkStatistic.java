/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polycafe.entities;

/**
 *
 * @author MSI THIN15
 */
public class DrinkStatistic extends Drink{
    private int totalQuantity; // Cột bổ sung để chứa SUM(quantity)
    
    public int getTotalQuantity() 
    { return totalQuantity; }
    public void setTotalQuantity(int totalQuantity) 
    { this.totalQuantity = totalQuantity; }
}
