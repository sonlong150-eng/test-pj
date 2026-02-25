/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polycafe.entities;

/**
 *
 * @author MSI THIN15
 */
public class UserStatistic extends User {
    private int totalBill; // Cột bổ sung để chứa COUNT(id)
    
    public int getTotalBill() { return totalBill; }
    public void setTotalBill(int totalBill) { this.totalBill = totalBill; }
}
